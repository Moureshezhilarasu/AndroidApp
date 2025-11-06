/*
 * Author: Mouresh Ezhilarasu
 */

package com.mouresh.expensetracker.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mouresh.expensetracker.R
import com.mouresh.expensetracker.data.Expense
import com.mouresh.expensetracker.databinding.ItemExpenseBinding
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class ExpenseListAdapter(
    private val onItemClick: (Expense) -> Unit
) : ListAdapter<Expense, ExpenseListAdapter.ExpenseViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = ItemExpenseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ExpenseViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ExpenseViewHolder(
        private val binding: ItemExpenseBinding,
        private val onItemClick: (Expense) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        private val currencyFormatter = NumberFormat.getCurrencyInstance(Locale.getDefault())

        fun bind(expense: Expense) {
            binding.apply {
                descriptionText.text = expense.description
                categoryText.text = expense.category
                dateText.text = dateFormatter.format(expense.date)
                
                val amount = expense.amount
                val formattedAmount = if (expense.isIncome) {
                    "+${currencyFormatter.format(amount)}"
                } else {
                    "-${currencyFormatter.format(amount)}"
                }
                
                amountText.text = formattedAmount
                amountText.setTextColor(
                    itemView.context.getColor(
                        if (expense.isIncome) android.R.color.holo_green_dark
                        else android.R.color.holo_red_dark
                    )
                )

                // Set category icon based on category
                categoryIcon.setImageResource(getCategoryIcon(expense.category))

                root.setOnClickListener { onItemClick(expense) }
            }
        }

        private fun getCategoryIcon(category: String): Int {
            return when (category.lowercase()) {
                "shopping" -> R.drawable.ic_shopping
                "food" -> R.drawable.ic_food
                "transport" -> R.drawable.ic_transport
                "entertainment" -> R.drawable.ic_entertainment
                "bills" -> R.drawable.ic_bills
                "salary" -> R.drawable.ic_salary
                else -> R.drawable.ic_misc
            }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Expense>() {
            override fun areItemsTheSame(oldItem: Expense, newItem: Expense): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Expense, newItem: Expense): Boolean {
                return oldItem == newItem
            }
        }
    }
}