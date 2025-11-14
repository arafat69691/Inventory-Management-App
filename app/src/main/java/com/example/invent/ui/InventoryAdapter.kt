package com.example.invent.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.invent.R
import com.example.invent.data.InventoryItem
import com.example.invent.databinding.ItemInventoryBinding

class InventoryAdapter(
    private val onItemClick: (InventoryItem) -> Unit,
    private val onDeleteClick: (InventoryItem) -> Unit
) : ListAdapter<InventoryItem, InventoryAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemInventoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemInventoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: InventoryItem) {
            binding.apply {
                tvName.text = item.name
                tvCategory.text = item.category
                tvQuantity.text = "Qty: ${item.quantity}"
                tvPrice.text = "$${String.format("%.2f", item.price)}"

                val isLowStock = item.quantity <= item.lowStockThreshold
                val color = if (isLowStock) {
                    ContextCompat.getColor(root.context, R.color.error)
                } else {
                    ContextCompat.getColor(root.context, R.color.success)
                }

                tvQuantity.setTextColor(color)
                tvLowStock.visibility = if (isLowStock) View.VISIBLE else View.GONE

                root.setOnClickListener { onItemClick(item) }
                btnDelete.setOnClickListener { onDeleteClick(item) }
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<InventoryItem>() {
        override fun areItemsTheSame(oldItem: InventoryItem, newItem: InventoryItem) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: InventoryItem, newItem: InventoryItem) =
            oldItem == newItem
    }
}
