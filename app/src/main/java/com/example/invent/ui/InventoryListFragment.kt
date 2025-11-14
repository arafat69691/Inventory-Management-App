package com.example.invent.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.invent.R
import com.example.invent.databinding.FragmentInventoryListBinding
import com.example.invent.viewmodel.InventoryViewModel

class InventoryListFragment : Fragment() {
    private  var _binding: FragmentInventoryListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InventoryViewModel by activityViewModels()
    private lateinit var adapter: InventoryAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
       _binding = FragmentInventoryListBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = InventoryAdapter(
            onItemClick = {item ->
                val action = InventoryListFragmentDirections
                    .actionInventoryListToItemDetail(item.id)
                findNavController().navigate(action)
            },
            onDeleteClick = {item ->
                viewModel.delete(item)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        viewModel.allItems.observe(viewLifecycleOwner){ items ->
            adapter.submitList(items)
            binding.emptyView.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
        binding.fabAdd.setOnClickListener{
            findNavController().navigate(R.id.action_inventoryList_to_addItem)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}