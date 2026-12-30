package com.mse.expensesplit.data

object MemberBalanceCalculator {
    fun calculateNetBalances(members: List<Member>, expenses: List<Expense>): Map<String, Long> =
        SettlementCalculator.calculateBalances(members, expenses)
            .associate { it.member.id to it.net }
}
