package com.mouresh.expensetracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.mouresh.expensetracker.databinding.FragmentDashboardBinding
import java.text.NumberFormat
import java.util.*

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by viewModels()
    private lateinit var adapter: ExpenseListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        adapter = ExpenseListAdapter(
            onItemClick = { expense ->
                // Navigate to expense details
                val action = DashboardFragmentDirections
                    .actionDashboardToExpenseDetail(expense.id)
                findNavController().navigate(action)
            }
        )
        binding.recentTransactionsRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@DashboardFragment.adapter
        }
    }

    private fun setupObservers() {
        // Observe total balance
        viewModel.getTotalByType(true).observe(viewLifecycleOwner) { totalIncome ->
            viewModel.getTotalByType(false).observe(viewLifecycleOwner) { totalExpense ->
                updateBalanceCard(totalIncome ?: 0.0, totalExpense ?: 0.0)
            }
        }

        // Observe recent transactions
        viewModel.allExpenses.observe(viewLifecycleOwner) { expenses ->
            // Show only the most recent transactions
            adapter.submitList(expenses.take(5))
        }
    }

    private fun setupListeners() {
        binding.addExpenseFab.setOnClickListener {
            findNavController().navigate(
                DashboardFragmentDirections.actionDashboardToAddExpense()
            )
        }
    }

    private fun updateBalanceCard(income: Double, expenses: Double) {
        val formatter = NumberFormat.getCurrencyInstance(Locale.getDefault())
        binding.totalIncomeText.text = formatter.format(income)
        binding.totalExpensesText.text = formatter.format(expenses)
        binding.totalBalanceText.text = formatter.format(income - expenses)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}