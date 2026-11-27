package com.example.karmika.feature.worker.earnings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.karmika.core.ui.designsystem.KarmikaDimensions
import com.example.karmika.feature.worker.earnings.components.EarningsMetricsRow
import com.example.karmika.feature.worker.earnings.components.EarningsOverviewCard
import com.example.karmika.feature.worker.earnings.components.ReadyToWithdrawCard
import com.example.karmika.feature.worker.earnings.components.RecentTransactionsCard

@Composable
fun WorkerEarningsScreen(
    viewModel: WorkerEarningsViewModel = hiltViewModel(),
    onWithdrawClick: () -> Unit = {},
    onHistoryClick: () -> Unit = {},
    onViewAllTransactions: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .verticalScroll(scrollState)
            .padding(horizontal = KarmikaDimensions.ScreenHorizontalPadding, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Top 4 Metric Cards Row
        EarningsMetricsRow(
            totalEarnings = uiState.totalEarnings,
            monthlyChange = uiState.monthlyEarningsChange,
            pendingAmount = uiState.pendingAmount,
            completedJobs = uiState.completedJobsCount,
            withdrawnAmount = uiState.withdrawnAmount
        )

        // 2. Earnings Overview Chart Card
        EarningsOverviewCard(
            selectedPeriod = uiState.selectedPeriod,
            onPeriodSelected = viewModel::onPeriodChanged
        )

        // 3. Ready To Withdraw Card
        ReadyToWithdrawCard(
            availableAmount = uiState.availableForWithdrawal,
            onWithdrawClick = onWithdrawClick,
            onHistoryClick = onHistoryClick
        )

        // 4. Recent Transactions Table Card
        RecentTransactionsCard(
            transactions = uiState.transactions,
            onViewAllClick = onViewAllTransactions
        )
    }
}
