package com.example.homework18.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.homework18.R

class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        val token = arguments?.getString("AUTH_TOKEN")
        val tvMessage = view.findViewById<TextView>(R.id.tvHomeMessage)
        tvMessage.text = "ავტორიზაცია წარმატებულია! Token: $token"
        return view
    }
}