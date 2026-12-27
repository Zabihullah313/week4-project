package com.mse.expensesplit

import com.mse.expensesplit.data.Group
import com.mse.expensesplit.ui.screens.filterGroups
import org.junit.Assert.assertEquals
import org.junit.Test

class GroupSearchTest {
    @Test
    fun filterGroups_matchesTrimmedCaseInsensitiveSubstring() {
        val northernTrip = Group("northern", "Northern Trip", emptyList(), emptyList())
        val weekendTrip = Group("weekend", "Weekend TRIP", emptyList(), emptyList())
        val groceries = Group("groceries", "Groceries", emptyList(), emptyList())
        val groups = listOf(northernTrip, weekendTrip, groceries)

        assertEquals(listOf(northernTrip, weekendTrip), filterGroups(groups, "  tRiP  "))
    }
}
