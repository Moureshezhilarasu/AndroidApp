/*
 * Author: Mouresh Ezhilarasu
 */

package com.mouresh.expensetracker.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.mouresh.expensetracker.R
import com.mouresh.expensetracker.data.Expense
import com.mouresh.expensetracker.databinding.FragmentAddExpenseBinding
import java.text.SimpleDateFormat
import java.util.*

class AddExpenseFragment : Fragment() {
    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ExpenseViewModel by viewModels()
    private var selectedDate = Calendar.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategoryDropdown()
        setupDatePicker()
        setupSaveButton()
    }

    private fun setupCategoryDropdown() {
        val categories = arrayOf(
            "Shopping",
            "Food",
            "Transport",
            "Entertainment",
            "Bills",
            "Salary",
            "Other"
        )
        val adapter = ArrayAdapter(requireContext(), R.layout.item_dropdown, categories)
        binding.categoryInput.setAdapter(adapter)
    }

    private fun setupDatePicker() {
        val dateFormatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        binding.dateInput.setText(dateFormatter.format(selectedDate.time))

        binding.dateInput.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    selectedDate.set(year, month, day)
                    binding.dateInput.setText(dateFormatter.format(selectedDate.time))
                },
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupSaveButton() {
        binding.saveButton.setOnClickListener {
            if (validateInputs()) {
                saveExpense()
            }
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true

        if (binding.amountInput.text.isNullOrEmpty()) {
            binding.amountInputLayout.error = "Please enter an amount"
            isValid = false
        } else {
            binding.amountInputLayout.error = null
        }

        if (binding.descriptionInput.text.isNullOrEmpty()) {
            binding.descriptionInputLayout.error = "Please enter a description"
            isValid = false
        } else {
            binding.descriptionInputLayout.error = null
        }

        if (binding.categoryInput.text.isNullOrEmpty()) {
            binding.categoryInputLayout.error = "Please select a category"
            isValid = false
        } else {
            binding.categoryInputLayout.error = null
        }

        return isValid
    }

    private fun saveExpense() {
        val amount = binding.amountInput.text.toString().toDouble()
        val description = binding.descriptionInput.text.toString()
        val category = binding.categoryInput.text.toString()
        val isIncome = binding.incomeSwitch.isChecked

        val expense = Expense(
            amount = amount,
            description = description,
            category = category,
            date = selectedDate.time,
            isIncome = isIncome
        )

        viewModel.insert(expense)
        Snackbar.make(
            binding.root,
            "Expense saved successfully",
            Snackbar.LENGTH_SHORT
        ).show()
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}