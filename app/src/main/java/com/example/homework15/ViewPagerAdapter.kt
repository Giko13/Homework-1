package com.homework15.ui.orders
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.homework15.ui.orders.OrderListFragment

class ViewPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 2
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> OrderListFragment.newInstance(isCompleted = false)
            1 -> OrderListFragment.newInstance(isCompleted = true)
            else -> OrderListFragment.newInstance(isCompleted = false)
        }
    }
}