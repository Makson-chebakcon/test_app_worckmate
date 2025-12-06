package com.example.mainscreen.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.mainscreen.R
import com.example.mainscreen.di.MainFeatureInjector
import com.example.mainscreen.domain.UserSelectionMapper
import com.example.mainscreen.ui.compose.MainScreen
import com.example.mainscreen.ui.event.MainUiEvent
import com.example.mainscreen.ui.vm.MainViewModel
import com.example.mainscreen.ui.vm.MainViewModelFactory
import com.example.toolbar.AppToolBar
import com.example.toolbar.ToolbarState
import javax.inject.Inject

class MainFragment : Fragment() {

    @Inject
    lateinit var viewModelFactory: MainViewModelFactory

    lateinit var navigator: MainNavigate
    private var mapper: UserSelectionMapper = UserSelectionMapper()

    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(this, viewModelFactory)[MainViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val injector = requireActivity().application as MainFeatureInjector
        injector.injectMain(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val composeView = requireView().findViewById<ComposeView>(R.id.composeViewMain)

        lifecycleScope.launchWhenStarted {
            viewModel.events.collect { event ->
                when (event) {
                    MainUiEvent.NavigateToNext -> {
                        navigator.navigateToNext(
                            mapper.mapGender(viewModel.genderData.value.orEmpty()) ,
                            mapper.mapCountry(viewModel.countyData.value.orEmpty())
                        )
                    }
                    MainUiEvent.NavigateToBack -> navigator.navigateToBack()
                    MainUiEvent.ErrorMessage -> Toast.makeText(
                        requireContext(),
                        "Ошибка: заполните поля",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        composeView.setContent {
            val state by viewModel.state.collectAsState()
            Column() {
                AppToolBar(
                    state = ToolbarState.MAIN,
                    onBackClick = { viewModel.sendEvent(MainUiEvent.NavigateToBack) }
                )

                MainScreen(
                    selectedGender = viewModel.genderData.observeAsState().value.orEmpty(),
                    selectedCountry = viewModel.countyData.observeAsState().value.orEmpty(),
                    onGenderSelected = { viewModel.updateGender(it) },
                    onCountrySelected = { viewModel.updateCountry(it) },
                    onButtonNextClick = { viewModel.sendEvent(MainUiEvent.NavigateToNext) }
                )
            }
        }
    }
}
