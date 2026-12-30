package com.mse.expensesplit

import com.mse.expensesplit.data.ExpenseErrors
import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.Member
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ExpenseValidatorTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val members = listOf(sara)

    @Test
    fun validate_zeroAmount_returnsAmountError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "0",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(errors.amount)
    }

    @Test
    fun validate_noParticipants_returnsError() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90000",
            payerId = sara.id, participantIds = emptyList(),
            members = members
        )
        assertNotNull(errors.participants)
    }

    @Test
    fun validate_blankTitle_returnsTitleError() {
        val emptyTitleErrors = ExpenseValidator.validate(
            title = "", amountText = "90000",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        val whitespaceTitleErrors = ExpenseValidator.validate(
            title = "   ", amountText = "90000",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(emptyTitleErrors.title)
        assertNotNull(whitespaceTitleErrors.title)
    }

    @Test
    fun validate_nonNumericOrNegativeAmount_returnsAmountError() {
        val nonNumericErrors = ExpenseValidator.validate(
            title = "Taxi", amountText = "abc",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        val negativeErrors = ExpenseValidator.validate(
            title = "Taxi", amountText = "-500",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(nonNumericErrors.amount)
        assertNotNull(negativeErrors.amount)
    }

    @Test
    fun validate_unknownPayer_returnsPayerError() {
        val unknownPayerErrors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90000",
            payerId = "unknown", participantIds = listOf(sara.id),
            members = members
        )
        val nullPayerErrors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90000",
            payerId = null, participantIds = listOf(sara.id),
            members = members
        )
        assertNotNull(unknownPayerErrors.payer)
        assertNotNull(nullPayerErrors.payer)
    }

    @Test
    fun validate_validExpense_returnsNoErrors() {
        val errors = ExpenseValidator.validate(
            title = "Taxi", amountText = "90000",
            payerId = sara.id, participantIds = listOf(sara.id),
            members = members
        )
        assertEquals(ExpenseErrors(), errors)
    }
}
