package com.assignment.pelecard_assignment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.assignment.pelecard_assignment.databinding.FragmentSecondBinding

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class SettingsFragment : Fragment() {

    private val viewModel: PaymentViewModel by activityViewModels()
    private var _binding: FragmentSecondBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.paymentsEnabled.observe(viewLifecycleOwner) {
            binding.settingsSwitchPayments.isChecked = it
        }

        binding.settingsSwitchPayments.isChecked = viewModel.paymentsEnabled.value
        binding.settingsSwitchPayments.setOnClickListener {
            viewModel.paymentsEnabled.value = !viewModel.paymentsEnabled.value
        }

        viewModel.currencyEnabled.observe(viewLifecycleOwner) {
            binding.settingsSwitchCurrency.isChecked = it
        }
        binding.settingsSwitchCurrency.isChecked = viewModel.currencyEnabled.value
        binding.settingsSwitchCurrency.setOnClickListener {
            viewModel.currencyEnabled.value = !viewModel.currencyEnabled.value
        }

        binding.settingsSwitchCurrency.setOnClickListener {
            viewModel.signatureEnabled.value = !viewModel.signatureEnabled.value
        }

        viewModel.signatureEnabled.observe(viewLifecycleOwner) {
            binding.settingsSwitchSignature.isChecked = it
        }
        binding.settingsSwitchSignature.setOnClickListener {
            viewModel.signatureEnabled.value = !viewModel.signatureEnabled.value
        }

        binding.buttonSecond.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onResume() {
        super.onResume()
        (activity as AppCompatActivity).supportActionBar?.let {
            it.setTitle(R.string.settings)
            it.show()
        }

    }
}