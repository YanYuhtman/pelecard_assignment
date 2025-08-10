package com.assignment.pelecard_assignment

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.assignment.pelecard_assignment.databinding.FragmentFirstBinding

class MainFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    private val binding get() = _binding!!

    private val viewModel: PaymentViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onAttach(context: Context) {
        super.onAttach(context)

    }
    private fun initPayments(){
        viewModel.paymentsEnabled.observe(viewLifecycleOwner){
            binding.switchPayments.isChecked = it
            binding.spinnerPayments.isEnabled = it
            if(!it) binding.spinnerPayments.setSelection(0)
        }
        binding.switchPayments.isChecked = viewModel.paymentsEnabled.value
        binding.switchPayments.setOnClickListener {
            viewModel.paymentsEnabled.value = !viewModel.paymentsEnabled.value
        }

        binding.spinnerPayments.adapter = ArrayAdapter<Int>(
            requireContext(),
            android.R.layout.simple_spinner_item,
            viewModel.paymentNums
        )

        binding.spinnerPayments.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                viewModel.payments = viewModel.paymentNums[position]
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {

            }
        }
    }
    private fun initCurrencyToggle(){
        binding.toggleCurrency.isChecked = viewModel.currencyType == CurrencyType.USD
        binding.toggleCurrency.setOnCheckedChangeListener { _, isChecked ->
            viewModel.currencyType = if (isChecked) CurrencyType.USD else CurrencyType.ILS
        }

    }

    private fun initSignature(){
        binding.switchSignature.isChecked = viewModel.signatureEnabled.value
        viewModel.signatureEnabled.observe(viewLifecycleOwner){
            binding.switchSignature.isChecked = it
        }
        binding.switchSignature.setOnClickListener {
            viewModel.signatureEnabled.value = !viewModel.signatureEnabled.value
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initPayments()
        initCurrencyToggle()
        initSignature()


        binding.buttonSettings.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }
        binding.buttonSubmit.setOnClickListener {
            try {
                viewModel.amount = binding.editTextAmount.text.toString().toDouble()
            }catch (e: NumberFormatException){
                viewModel.amount = 0.0
            }

            if(viewModel.signatureEnabled.value)
                findNavController().navigate(R.id.action_MainFragment_to_signatureFragment)
            else
                findNavController().navigate(R.id.action_MainFragment_to_receiptFragment)
        }
        binding.buttonExit.setOnClickListener {
            activity?.finish()
        }
        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onResume() {
        super.onResume()
        (activity as AppCompatActivity).supportActionBar?.hide()
    }
}