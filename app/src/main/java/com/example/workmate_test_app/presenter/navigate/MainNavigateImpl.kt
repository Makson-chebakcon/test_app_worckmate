package com.example.workmate_test_app.presenter.navigate

import android.util.Log
import androidx.fragment.app.FragmentActivity
import com.example.listscreen.presenter.ListFragment
import com.example.mainscreen.ui.MainNavigate
import com.example.workmate_test_app.R

class MainNavigateImpl(
    private val activity: FragmentActivity,
) : MainNavigate {

    override fun navigateToNext(gender: String, country: String) {


        Log.d("nav", "nav to list")
        activity.supportFragmentManager.beginTransaction()
            .replace(
                R.id.fragment_container,
                ListFragment.newInstance(gender, country)
            )
            .addToBackStack(null)
            .commit()
    }

    override fun navigateToBack() {
        activity.supportFragmentManager.popBackStack()
    }
}
