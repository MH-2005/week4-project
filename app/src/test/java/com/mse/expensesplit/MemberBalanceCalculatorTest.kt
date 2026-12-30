package com.mse.expensesplit

import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.Member
import com.mse.expensesplit.data.MemberBalanceCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class MemberBalanceCalculatorTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val ali = Member(id = "ali", name = "Ali")
    private val nima = Member(id = "nima", name = "Nima")
    private val members = listOf(sara, ali, nima)
    private val allIds = listOf(sara.id, ali.id, nima.id)

    @Test
    fun calculateNetBalances_singleExpense_computesCorrectNet() {
        val taxi = Expense(
            title = "Taxi",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = allIds
        )

        val balances = MemberBalanceCalculator.calculateNetBalances(members, listOf(taxi))

        assertEquals(
            mapOf(
                sara.id to 60_000L,
                ali.id to -30_000L,
                nima.id to -30_000L
            ),
            balances
        )
    }

    @Test
    fun calculateNetBalances_twoExpenses_combinesBalances() {
        val taxi = Expense(
            title = "Taxi",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = allIds
        )
        val dinner = Expense(
            title = "Dinner",
            amount = 60_000L,
            paidById = ali.id,
            participantIds = allIds
        )

        val balances = MemberBalanceCalculator.calculateNetBalances(members, listOf(taxi, dinner))

        assertEquals(
            mapOf(
                sara.id to 40_000L,
                ali.id to 10_000L,
                nima.id to -50_000L
            ),
            balances
        )
    }

    @Test
    fun calculateNetBalances_noExpenses_returnsZeroForAllMembers() {
        val balances = MemberBalanceCalculator.calculateNetBalances(members, emptyList())

        assertEquals(
            mapOf(
                sara.id to 0L,
                ali.id to 0L,
                nima.id to 0L
            ),
            balances
        )
    }
}
