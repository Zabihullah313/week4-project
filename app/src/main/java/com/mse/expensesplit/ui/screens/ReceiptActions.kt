package com.mse.expensesplit.ui.screens

import com.mse.expensesplit.data.GroupStore

internal fun deleteReceiptExpense(groupId: String, expenseId: String) {
    GroupStore.removeExpense(groupId, expenseId)
}
