package com.mse.expensesplit

import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class RemoveExpenseTest {

    @Before
    fun setUp() {
        GroupStore.reset()
    }

    @Test
    fun removeExpense_existingId_removesOnlyThatExpense() {
        val group = GroupStore.createGroup("Trip")
        val sara = GroupStore.addMember(group.id, "Sara")
        val ali = GroupStore.addMember(group.id, "Ali")
        val taxi = Expense(
            title = "Taxi",
            amount = 90000L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id)
        )
        val dinner = Expense(
            title = "Dinner",
            amount = 60000L,
            paidById = ali.id,
            participantIds = listOf(sara.id, ali.id)
        )
        GroupStore.addExpense(group.id, taxi)
        GroupStore.addExpense(group.id, dinner)

        GroupStore.removeExpense(group.id, taxi.id)

        assertEquals(listOf(dinner), GroupStore.groupById(group.id)?.expenses)
    }

    @Test
    fun removeExpense_unknownId_leavesExpensesUnchanged() {
        val group = GroupStore.createGroup("Trip")
        val sara = GroupStore.addMember(group.id, "Sara")
        val ali = GroupStore.addMember(group.id, "Ali")
        val taxi = Expense(
            title = "Taxi",
            amount = 90000L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id)
        )
        val dinner = Expense(
            title = "Dinner",
            amount = 60000L,
            paidById = ali.id,
            participantIds = listOf(sara.id, ali.id)
        )
        GroupStore.addExpense(group.id, taxi)
        GroupStore.addExpense(group.id, dinner)

        GroupStore.removeExpense(group.id, "non-existent-id")

        assertEquals(listOf(taxi, dinner), GroupStore.groupById(group.id)?.expenses)
    }
}
