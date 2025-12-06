package com.example.listscreen.presenter

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.listscreen.R

class ListFragment : Fragment() {
    private var gender: String? = null
    private var country: String? = null

    companion object {
        private const val ARG_GENDER = "gender"
        private const val ARG_COUNTRY = "country"

        fun newInstance(gender: String, country: String): ListFragment {
            return ListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_GENDER, gender)
                    putString(ARG_COUNTRY, country)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            gender = it.getString(ARG_GENDER)
            country = it.getString(ARG_COUNTRY)
        }
        Log.d("nav", "nav to list")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.textView).text = gender
        view.findViewById<TextView>(R.id.textView2).text = country
    }



}