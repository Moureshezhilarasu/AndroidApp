package com.mouresh.expensetracker.data

import androidx.annotation.WorkerThread
import kotlinx.coroutines.flow.Flow
import java.util.Date

class ExpenseRepository(private val expenseDao: ExpenseDao) {
    val allExpenses: Flow<List<Expense>> = expenseDao.getAllExpenses()

    fun getExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<Expense>> =
        expenseDao.getExpensesByDateRange(startDate, endDate)

    fun getExpensesByType(isIncome: Boolean): Flow<List<Expense>> =
        expenseDao.getExpensesByType(isIncome)

    fun getTotalByType(isIncome: Boolean): Flow<Double?> =
        expenseDao.getTotalByType(isIncome)

    @WorkerThread
    suspend fun insert(expense: Expense) {
        expenseDao.insert(expense)
    }

    @WorkerThread
    suspend fun update(expense: Expense) {
        expenseDao.update(expense)
    }

    @WorkerThread
    suspend fun delete(expense: Expense) {
        expenseDao.delete(expense)
    }
}