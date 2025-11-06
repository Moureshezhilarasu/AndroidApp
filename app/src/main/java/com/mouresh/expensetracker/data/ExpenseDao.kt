/*
 * Author: Mouresh Ezhilarasu
 */

package com.mouresh.expensetracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE isIncome = :isIncome ORDER BY date DESC")
    fun getExpensesByType(isIncome: Boolean): Flow<List<Expense>>

    @Query("SELECT SUM(amount) FROM expenses WHERE isIncome = :isIncome")
    fun getTotalByType(isIncome: Boolean): Flow<Double?>

    @Insert
    suspend fun insert(expense: Expense)

    @Update
    suspend fun update(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)
}