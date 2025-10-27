package com.summery3
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.summery3.databinding.FragmentConfigurationBinding

class ConfigurationFragment : Fragment(R.layout.fragment_configuration) {
    private var binding: FragmentConfigurationBinding? = null
    private var selectedSize = 3
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentConfigurationBinding.bind(view)
        binding?.radioGroupSize?.setOnCheckedChangeListener { group, checkedId ->
            val radioButton = group.findViewById<RadioButton>(checkedId)
            selectedSize = when (radioButton.id) {
                R.id.radio3x3 -> 3
                R.id.radio4x4 -> 4
                R.id.radio5x5 -> 5
                else -> 3
            }
        }
        binding?.buttonStartGame?.setOnClickListener {
            val action = ConfigurationFragmentDirections
                .actionConfigurationFragmentToGameFragment(boardSize = selectedSize)
            findNavController().navigate(action)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}