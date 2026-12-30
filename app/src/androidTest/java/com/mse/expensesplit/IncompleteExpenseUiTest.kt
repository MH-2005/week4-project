package com.mse.expensesplit

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.GroupStore
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IncompleteExpenseUiTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        rule.runOnUiThread {
            GroupStore.reset()
        }
    }

    @Test
    fun submitIncompleteExpense_showsErrorsAndKeepsReceiptEmpty() {
        rule.onNodeWithTag("newGroup").performClick()
        rule.onNodeWithTag("groupName").performTextInput("Trip")
        rule.onNodeWithTag("createGroup").performClick()
        rule.onNodeWithText("Trip").performClick()

        rule.onNodeWithTag("memberName").performTextInput("Sara")
        rule.onNodeWithTag("addMember").performScrollTo().performClick()

        rule.onNodeWithTag("saveExpense").performScrollTo().performClick()

        rule.onNodeWithTag("titleError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("amountError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("payerError").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("participantsError").performScrollTo().assertIsDisplayed()

        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()
        rule.onNodeWithText("No expenses yet.").assertIsDisplayed()
        rule.onAllNodesWithTag("receiptRow").assertCountEquals(0)
        assertEquals(0, GroupStore.allGroups().single().expenses.size)
    }
}
