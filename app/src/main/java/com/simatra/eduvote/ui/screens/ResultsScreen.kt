package com.simatra.eduvote.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.simatra.eduvote.data.models.Candidate
import com.simatra.eduvote.data.models.ElectionPhase
import com.simatra.eduvote.navigation.Screen
import com.simatra.eduvote.ui.components.*
import com.simatra.eduvote.ui.theme.*
import com.simatra.eduvote.viewmodel.EduVoteViewModel
import java.util.Calendar

@Composable
fun ResultsScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state by vm.resultsState.collectAsState()

    // ✅ Dynamic current year
    val currentYear = remember { Calendar.getInstance().get(Calendar.YEAR) }

    LaunchedEffect(Unit) {
        vm.loadResults()
        vm.startAutoRefreshResults()
    }

    Scaffold(
        topBar = {
            EduVoteTopBar(
                title = "Election Results",
                // ✅ FIX: explicit navigation instead of popBackStack()
                onBack = {
                    navController.navigate(Screen.Landing.route) {
                        popUpTo(Screen.Landing.route) { inclusive = false }
                    }
                },
                actions = {
                    IconButton(onClick = { vm.loadResults() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = MutedColor)
                    }
                }
            )
        },
        containerColor = Navy
    ) { padding ->
        when {
            state.isLoading -> LoadingScreen("Loading results…")
            state.error != null -> {
                Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("⚠️", fontSize = 40.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(state.error!!, color = MutedColor, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        Spacer(Modifier.height(16.dp))
                        SecondaryButton("Retry", onClick = { vm.loadResults() })
                    }
                }
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Navy, NavyLight)))
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    // ✅ Dynamic year header
                    val phase = state.status?.let { ElectionPhase.fromValue(it.phase) }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Text(
                            "MUST Student Election $currentYear",
                            color = MutedColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (phase == ElectionPhase.VOTING) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                PulsingDot(GreenColor)
                                EduVoteBadge("Live", BadgeType.GREEN)
                            }
                        }
                        if (phase == ElectionPhase.CLOSED) EduVoteBadge("Final", BadgeType.BLUE)
                    }

                    // Stats row
                    state.status?.let { status ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            StatCard("👥", "${status.totalVoters}", "Registered", BlueColor, Modifier.weight(1f))
                            StatCard("🗳️", "${status.votedCount}", "Voted", GreenColor, Modifier.weight(1f))
                            StatCard("📊", "${status.turnoutPercent}%", "Turnout", Accent, Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(16.dp))

                        EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Voter Turnout", fontWeight = FontWeight.SemiBold, color = WhiteColor)
                                Text("${status.turnoutPercent}%", color = Accent, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(10.dp))
                            EduVoteProgressBar(progress = status.turnoutPercent / 100f, height = 12)
                            Spacer(Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("${status.votedCount} voted", color = MutedColor, fontSize = 12.sp)
                                Text("${status.totalVoters - status.votedCount} pending", color = MutedColor, fontSize = 12.sp)
                            }
                        }
                        Spacer(Modifier.height(20.dp))
                    }

                    // ✅ Results grouped by position — school-aware ordering
                    state.positions.forEach { position ->
                        PositionResultCard(
                            position = position,
                            candidates = state.candidates.filter { it.position == position }
                        )
                        Spacer(Modifier.height(16.dp))
                    }

                    if (state.candidates.isEmpty() || state.candidates.all { it.votes == 0 }) {
                        AlertBanner("ℹ️ No votes cast yet. Results will appear in real time.", AlertType.INFO)
                    }

                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun PositionResultCard(position: String, candidates: List<Candidate>) {
    val totalVotes = candidates.sumOf { it.votes }
    val sorted     = candidates.sortedByDescending { it.votes }
    val leader     = sorted.firstOrNull()

    EduVoteCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(position, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
            Text("$totalVotes votes", color = MutedColor, fontSize = 12.sp)
        }
        EduDivider(modifier = Modifier.padding(bottom = 12.dp))

        sorted.forEachIndexed { index, candidate ->
            val pct      = if (totalVotes > 0) (candidate.votes.toFloat() / totalVotes) else 0f
            val isLeader = candidate.id == leader?.id && candidate.votes > 0

            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp), verticalAlignment = Alignment.Top) {
                Text(
                    when { index == 0 && totalVotes > 0 -> "🥇"; index == 1 -> "🥈"; index == 2 -> "🥉"; else -> "#${index + 1}" },
                    fontSize = 16.sp, modifier = Modifier.width(32.dp).padding(top = 2.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                            Text(candidate.avatar, fontSize = 16.sp)
                            Text(candidate.name, fontWeight = if (isLeader) FontWeight.Bold else FontWeight.Normal, color = if (isLeader) WhiteColor else MutedColor, fontSize = 14.sp)
                            if (isLeader) EduVoteBadge("Leading", BadgeType.YELLOW)
                        }
                        Text("${(pct * 100).toInt()}%", color = if (isLeader) Accent else MutedColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(6.dp))
                    EduVoteProgressBar(progress = pct, gradient = isLeader)
                    Spacer(Modifier.height(3.dp))
                    Text("${candidate.votes} votes", color = MutedColor, fontSize = 11.sp)
                }
            }
        }
    }
}