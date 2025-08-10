package com.assignment.pelecard_assignment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.assignment.pelecard_assignment.databinding.FragmentReceiptBinding


class ReceiptFragment : Fragment() {

    private var _binding: FragmentReceiptBinding? = null
    private val viewModel: PaymentViewModel by activityViewModels()

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentReceiptBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textViewReceiptAmount.text = "${viewModel.amount}"
        binding.textViewReceiptCurrency.text = "${viewModel.currencyType}"
        if(viewModel.signatureEnabled.value && viewModel.signature != null){
            binding.signatureView.setImageBitmap(viewModel.signature)
            binding.signatureView.visibility = View.VISIBLE
        }else
            binding.signatureView.visibility = View.GONE


        binding.receiptButtonFinish.setOnClickListener {
            findNavController().navigate(R.id.action_receiptFragment_to_MainFragment)

        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    override fun onResume() {
        super.onResume()
        (activity as AppCompatActivity).supportActionBar?.hide()
    }
}