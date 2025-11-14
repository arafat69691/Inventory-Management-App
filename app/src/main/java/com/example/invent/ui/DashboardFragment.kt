package com.example.invent.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.invent.R
import com.example.invent.databinding.FragmentDashboardBinding
import com.example.invent.viewmodel.InventoryViewModel


class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = InventoryAdapter(
            onItemClick = {},
            onDeleteClick = {}
        )

        binding.rvLowStock.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLowStock.adapter = adapter

        viewModel.allItems.observe(viewLifecycleOwner) { items ->
            binding.tvTotalItems.text = items.size.toString()
            val totalValue = items.sumOf { it.price * it.quantity }
            binding.tvTotalValue.text = "${String.format("%.2f", totalValue)}"
        }

        viewModel.lowStockItems.observe(viewLifecycleOwner) { lowStockItems ->
            binding.tvLowStockCount.text = lowStockItems.size.toString()
            adapter.submitList(lowStockItems.take(5))
        }

        viewModel.categories.observe(viewLifecycleOwner) { categories ->
            binding.tvCategories.text = categories.size.toString()
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}