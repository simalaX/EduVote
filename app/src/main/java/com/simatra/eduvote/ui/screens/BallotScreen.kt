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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.simatra.eduvote.data.models.Candidate
import com.simatra.eduvote.navigation.Screen
import com.simatra.eduvote.ui.components.*
import com.simatra.eduvote.ui.theme.*
import com.simatra.eduvote.viewmodel.EduVoteViewModel

@Composable
fun BallotScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state by vm.ballotState.collectAsState()

    LaunchedEffect(Unit) { vm.loadBallot() }

    // Navigate away if no session
    val voterToken by vm.voterToken.collectAsState()
    LaunchedEffect(voterToken) {
        if (voterToken == null && !state.submitted) {
            navController.navigate(Screen.VoterLogin.route) { popUpTo(0) }
        }
    }

    when {
        state.isLoading -> LoadingScreen("Loading ballot…")
        state.submitted -> SubmittedScreen(
            onHome = { navController.navigate(Screen.Landing.route) { popUpTo(0) } },
            onResults = { navController.navigate(Screen.Results.route) { popUpTo(0) } }
        )
        else -> {
            // Confirm dialog
            if (state.showConfirm) {
                ConfirmVoteDialog(
                    positions = state.positions,
                    candidates = state.candidates,
                    selections = state.selections,
                    onConfirm = { vm.submitVote() },
                    onDismiss = { vm.showConfirmDialog(false) }
                )
            }

            Scaffold(
                topBar = {
                    EduVoteTopBar(
                        title = "Official Ballot",
                        onBack = null  // No going back mid-vote
                    )
                },
                containerColor = Navy,
                bottomBar = {
                    Column(
                        modifier = Modifier
                            .background(Navy)
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        state.error?.let {
                            AlertBanner(it, AlertType.ERROR)
                            Spacer(Modifier.height(10.dp))
                        }
                        PrimaryButton(
                            text = if (state.isSubmitting) "Submitting…" else "Review & Submit Ballot →",
                            onClick = {
                                val unfilled = state.positions.filter { !state.selections.containsKey(it) }
                                if (unfilled.isEmpty()) vm.showConfirmDialog(true)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            isLoading = state.isSubmitting
                        )
                    }
                }
            ) { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Navy, Color(0xFF0D1629))))
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    // Voter info header
                    EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🎓", fontSize = 24.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(state.voterName, fontWeight = FontWeight.Bold, color = WhiteColor)
                                Text(state.voterAdm, color = Accent, fontSize = 13.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))

                    AlertBanner(
                        "⚠️ You can only vote once. Choose carefully — votes are final.",
                        AlertType.WARNING
                    )
                    Spacer(Modifier.height(16.dp))

                    // Progress
                    val selected = state.selections.size
                    val total    = state.positions.size
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "$selected/$total positions",
                            color = MutedColor,
                            fontSize = 12.sp,
                            modifier = Modifier.width(90.dp)
                        )
                        EduVoteProgressBar(
                            progress = if (total > 0) selected.toFloat() / total else 0f,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(24.dp))

                    // Positions
                    state.positions.forEach { position ->
                        BallotSection(
                            position = position,
                            candidates = state.candidates.filter { it.position == position },
                            selectedId = state.selections[position],
                            onSelect = { id -> vm.selectCandidate(position, id) }
                        )
                        Spacer(Modifier.height(24.dp))
                    }

                    Spacer(Modifier.height(80.dp))
                }
            }
        }
    }
}

@Composable
private fun BallotSection(
    position: String,
    candidates: List<Candidate>,
    selectedId: String?,
    onSelect: (String) -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0x1AF0A500))
                    .border(1.dp, Color(0x40F0A500), RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Text(position, color = Accent, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            if (selectedId == null) {
                Text("* Required", color = RedColor, fontSize = 11.sp)
            } else {
                Text("✓ Selected", color = GreenColor, fontSize = 11.sp)
            }
        }

        candidates.forEach { candidate ->
            val isSelected = selectedId == candidate.id
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isSelected) Color(0x0FF0A500) else Color(0x08FFFFFF)
                    )
                    .border(
                        2.dp,
                        if (isSelected) Accent else BorderColor,
                        RoundedCornerShape(12.dp)
                    )
                    .clickable { onSelect(candidate.id) }
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(candidate.avatar, fontSize = 28.sp, modifier = Modifier.padding(end = 14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(candidate.name, fontWeight = FontWeight.Bold, color = WhiteColor, fontSize = 15.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(candidate.manifesto, color = MutedColor, fontSize = 12.sp, lineHeight = 18.sp)
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(androidx.compose.foundation.shape.CircleShape)
                                    .border(2.dp, if (isSelected) Accent else MutedColor, androidx.compose.foundation.shape.CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(androidx.compose.foundation.shape.CircleShape)
                                            .background(Accent)
                                    )
                                }
                            }
                            Text(
                                if (isSelected) "Selected" else "Select",
                                color = if (isSelected) Accent else MutedColor,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConfirmVoteDialog(
    positions: List<String>,
    candidates: List<Candidate>,
    selections: Map<String, String>,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = NavyLight,
            border = BorderStroke(1.dp, BorderColor)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Confirm Your Vote", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Review your selections below. This cannot be undone.",
                    color = MutedColor,
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(16.dp))
                EduDivider()
                Spacer(Modifier.height(12.dp))

                positions.forEach { pos ->
                    val chosen = candidates.find { it.id == selections[pos] }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(pos, color = MutedColor, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        Text(
                            "${chosen?.avatar} ${chosen?.name}",
                            color = Accent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                    EduDivider()
                }

                Spacer(Modifier.height(20.dp))

                AlertBanner("⚠️ Once submitted, your vote cannot be changed.", AlertType.WARNING)

                Spacer(Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SecondaryButton("← Edit", onDismiss, modifier = Modifier.weight(1f))
                    Button(
                        onClick = onConfirm,
                        modifier = Modifier.weight(1f).height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = GreenColor, contentColor = Navy)
                    ) {
                        Text("✅ Submit Final", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun SubmittedScreen(onHome: () -> Unit, onResults: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Text("🎉", fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text("Vote Cast!", style = MaterialTheme.typography.displayMedium, color = GreenColor)
            Spacer(Modifier.height(8.dp))
            Text(
                "Your ballot has been recorded successfully.",
                color = MutedColor,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            AlertBanner("🔒 Your vote is locked and secure. You cannot vote again.", AlertType.SUCCESS)
            Spacer(Modifier.height(28.dp))
            PrimaryButton("View Live Results", onResults, modifier = Modifier.fillMaxWidth(), icon = Icons.Default.BarChart)
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Back to Home", onHome, modifier = Modifier.fillMaxWidth())
        }
    }
}
