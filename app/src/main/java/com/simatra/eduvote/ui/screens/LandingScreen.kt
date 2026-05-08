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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.simatra.eduvote.data.models.ElectionPhase
import com.simatra.eduvote.navigation.Screen
import com.simatra.eduvote.ui.components.*
import com.simatra.eduvote.ui.theme.*
import com.simatra.eduvote.viewmodel.EduVoteViewModel
import java.util.Calendar

@Composable
fun LandingScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state by vm.landingState.collectAsState()
    val currentYear = remember { Calendar.getInstance().get(Calendar.YEAR) }

    // ✅ Secret admin access — tap the logo 5 times quickly
    var secretTapCount by remember { mutableStateOf(0) }
    var lastTapTime    by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) { vm.loadElectionStatus() }

    Scaffold(containerColor = Navy) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Navy, NavyLight)))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ✅ MUST Logo / Title — tap 5 times quickly to access admin login (hidden)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable {
                        val now = System.currentTimeMillis()
                        if (now - lastTapTime < 600) {
                            secretTapCount++
                            if (secretTapCount >= 5) {
                                secretTapCount = 0
                                navController.navigate(Screen.AdminLogin.route)
                            }
                        } else {
                            secretTapCount = 1
                        }
                        lastTapTime = now
                    }
                    .padding(12.dp)
            ) {
                Text("🎓", fontSize = 64.sp, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                Text(
                    "Student E-Voting System",
                    style = MaterialTheme.typography.displayLarge,
                    textAlign = TextAlign.Center,
                    color = WhiteColor
                )
                Text(
                    "School Elections",
                    color = MutedColor,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    "Student Election $currentYear",
                    color = Accent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(Modifier.height(32.dp))

            // Election phase status
            when {
                state.isLoading -> {
                    CircularProgressIndicator(color = Accent, modifier = Modifier.size(32.dp))
                }
                state.error != null -> {
                    AlertBanner("⚠️ ${state.error}", AlertType.ERROR)
                    Spacer(Modifier.height(16.dp))
                    SecondaryButton("Retry", onClick = { vm.loadElectionStatus() })
                }
                else -> {
                    // Phase badge
                    state.status?.let { status ->
                        val phase = ElectionPhase.fromValue(status.phase)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 24.dp)
                        ) {
                            EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Election Status", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                        Text(
                                            when (phase) {
                                                ElectionPhase.REGISTRATION -> "Registration is open"
                                                ElectionPhase.VOTING       -> "Voting is live now!"
                                                ElectionPhase.CLOSED       -> "Election has closed"
                                            },
                                            color = MutedColor, fontSize = 12.sp
                                        )
                                    }
                                    when (phase) {
                                        ElectionPhase.REGISTRATION -> EduVoteBadge("Registration", BadgeType.YELLOW)
                                        ElectionPhase.VOTING       -> EduVoteBadge("🟢 Live", BadgeType.GREEN)
                                        ElectionPhase.CLOSED       -> EduVoteBadge("Closed", BadgeType.BLUE)
                                    }
                                }
                                if (status.totalVoters > 0) {
                                    Spacer(Modifier.height(12.dp))
                                    EduVoteProgressBar(progress = status.turnoutPercent / 100f, height = 8)
                                    Spacer(Modifier.height(4.dp))
                                    Text("${status.turnoutPercent}% turnout — ${status.votedCount} of ${status.totalVoters} voted", color = MutedColor, fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    // Action buttons based on phase
                    val phase = state.phase
                    if (phase == ElectionPhase.REGISTRATION) {
                        PrimaryButton(
                            text = "Register to Vote",
                            onClick = { navController.navigate(Screen.Register.route) },
                            modifier = Modifier.fillMaxWidth(),
                            icon = Icons.Default.HowToReg
                        )
                        Spacer(Modifier.height(12.dp))
                        SecondaryButton(
                            text = "Already registered? Go to Voting →",
                            onClick = { navController.navigate(Screen.VoterLogin.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    if (phase == ElectionPhase.VOTING) {
                        PrimaryButton(
                            text = "Cast Your Vote 🗳️",
                            onClick = { navController.navigate(Screen.VoterLogin.route) },
                            modifier = Modifier.fillMaxWidth(),
                            icon = Icons.Default.HowToVote
                        )
                    }

                    if (phase == ElectionPhase.CLOSED || phase == ElectionPhase.VOTING) {
                        Spacer(Modifier.height(12.dp))
                        SecondaryButton(
                            text = "View Live Results →",
                            onClick = { navController.navigate(Screen.Results.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(Modifier.height(40.dp))

            // Footer
            Text(
                "Powered by Simatra P Corporation",
                color = MutedColor,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
            // ✅ No admin button visible — tap logo 5× to access
        }
    }
}