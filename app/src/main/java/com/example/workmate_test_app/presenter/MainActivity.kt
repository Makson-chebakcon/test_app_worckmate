package com.example.workmate_test_app.presenter

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentContainerView
import com.example.mainscreen.ui.MainFragment
import com.example.workmate_test_app.R
import com.example.workmate_test_app.presenter.navigate.MainNavigateImpl

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        if (supportFragmentManager.findFragmentById(R.id.fragment_container) == null) {
            val mainFragment = MainFragment()
            mainFragment.navigator = MainNavigateImpl(this)

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, mainFragment)
                .commit()
        }

    }
}