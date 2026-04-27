package com.example.lab5rmp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class MessageFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_message, container, false)
        val textView = view.findViewById<TextView>(R.id.fragmentText)
        textView.text = arguments?.getString("message") ?: "No message"
        return view
    }

    companion object {
        fun newInstance(message: String): MessageFragment {
            val fragment = MessageFragment()
            val args = Bundle()
            args.putString("message", message)
            fragment.arguments = args
            return fragment
        }
    }
}
