package com.example.invent.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.invent.R
import com.example.invent.data.InventoryItem
import com.example.invent.databinding.FragmentAddItemBinding
import com.example.invent.databinding.FragmentInventoryListBinding
import com.example.invent.viewmodel.InventoryViewModel


class AddItemFragment : Fragment() {
   private var _binding: FragmentAddItemBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddItemBinding.inflate(inflater,container,false)
        return binding.root
         }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategorySpinner()
        binding.btnSave.setOnClickListner{
            saveItem()
        }
        binding.btnCancel.setOnClickListner{
            findNavController().navigateUp()
        }
    }
    private fun setupCategorySpinner(){
        val categories = listOf(
            "Electronics", "Furniture","Clothing","Food","Books","Tools","Other"
        )
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )
        binding.spinnerCategory.adapter = adapter
    }
    private fun saveItem() {
        val name = binding.etName.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()
        val quantityStr = binding.etQuantity.text.toString().trim()
        val priceStr = binding.etPrice.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val thresholdStr = binding.etThreshold.text.toString().trim()

        if (name.isEmpty() || quantityStr.isEmpty() ||
            priceStr.isEmpty() || thresholdStr.isEmpty()) {
            Toast.makeText(requireContext(),
                "Please fill all required fields",
                Toast.LENGTH_SHORT).show()
            return
        }

        val item = InventoryItem(
            name = name,
            category = category,
            quantity = quantityStr.toIntOrNull() ?: 0,
            price = priceStr.toDoubleOrNull() ?: 0.0,
            description = description,
            lowStockThreshold = thresholdStr.toIntOrNull() ?: 5
        )

        viewModel.insert(item)
        Toast.makeText(requireContext(), "Item added successfully", Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
