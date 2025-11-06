package com.mouresh.expensetracker.ui

import android.app.Application
import androidx.lifecycle.*
import com.mouresh.expensetracker.data.Expense
import com.mouresh.expensetracker.data.ExpenseDatabase
import com.mouresh.expensetracker.data.ExpenseRepository
import kotlinx.coroutines.launch
import java.util.Date

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ExpenseRepository
    val allExpenses: LiveData<List<Expense>>

    init {
        val expenseDao = ExpenseDatabase.getDatabase(application).expenseDao()
        repository = ExpenseRepository(expenseDao)
        allExpenses = repository.allExpenses.asLiveData()
    }

    fun getExpensesByDateRange(startDate: Date, endDate: Date) =
        repository.getExpensesByDateRange(startDate, endDate).asLiveData()

    fun getExpensesByType(isIncome: Boolean) =
        repository.getExpensesByType(isIncome).asLiveData()

    fun getTotalByType(isIncome: Boolean) =
        repository.getTotalByType(isIncome).asLiveData()

    fun insert(expense: Expense) = viewModelScope.launch {
        repository.insert(expense)
    }

    fun update(expense: Expense) = viewModelScope.launch {
        repository.update(expense)
    }

    fun delete(expense: Expense) = viewModelScope.launch {
        repository.delete(expense)
    }
}