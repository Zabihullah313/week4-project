package com.mse.expensesplit

import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.data.SettlementCalculator
import com.mse.expensesplit.data.Transfer
import com.mse.expensesplit.ui.screens.deleteReceiptExpense
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ReceiptActionsTest {
    @Before
    @After
    fun resetStore() {
        GroupStore.reset()
    }

    @Test
    fun deleteExpense_refreshesReceiptFromRemainingExpenses() {
        val group = GroupStore.createGroup("Grocery and Dinner")
        val sara = GroupStore.addMember(group.id, "Sara")
        val ali = GroupStore.addMember(group.id, "Ali")
        val nima = GroupStore.addMember(group.id, "Nima")
        val participants = listOf(sara.id, ali.id, nima.id)
        val grocery = Expense(title = "Grocery", amount = 120_000L, paidById = sara.id, participantIds = participants)
        val dinner = Expense(title = "Dinner", amount = 90_000L, paidById = ali.id, participantIds = participants)
        GroupStore.addExpense(group.id, grocery)
        GroupStore.addExpense(group.id, dinner)

        deleteReceiptExpense(group.id, dinner.id)

        val updatedGroup = checkNotNull(GroupStore.groupById(group.id))
        assertEquals(listOf(grocery), updatedGroup.expenses)
        assertEquals(120_000L, updatedGroup.expenses.sumOf { it.amount })
        assertEquals(
            listOf(Transfer(ali.id, sara.id, 40_000L), Transfer(nima.id, sara.id, 40_000L)),
            SettlementCalculator.calculateTransfers(updatedGroup.members, updatedGroup.expenses)
        )
    }
}
