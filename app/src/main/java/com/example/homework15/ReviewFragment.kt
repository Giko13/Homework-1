package com.example.homework15.ui.orders
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.example.homework15.R

class ReviewFragment : DialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_review, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val orderId = arguments?.getInt(ARG_ORDER_ID)
    }
    companion object {
        private const val ARG_ORDER_ID = "order_id"
        fun newInstance(orderId: Int): ReviewFragment {
            val fragment = ReviewFragment()
            val args = Bundle()
            args.putInt(ARG_ORDER_ID, orderId)
            fragment.arguments = args
            return fragment
        }
    }
}