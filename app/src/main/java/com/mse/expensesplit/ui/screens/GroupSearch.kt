package com.mse.expensesplit.ui.screens

import com.mse.expensesplit.data.Group

internal fun filterGroups(groups: List<Group>, query: String): List<Group> {
    val trimmedQuery = query.trim()
    if (trimmedQuery.isEmpty()) return groups

    return groups.filter { it.name.contains(trimmedQuery, ignoreCase = true) }
}
