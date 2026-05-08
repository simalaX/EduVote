package com.simatra.eduvote.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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

@Composable
fun VoterLoginScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state by vm.voterLoginState.collectAsState()

    var admNo    by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.loadPhaseForLogin() }

    // ✅ FIX: Navigate FIRST, then reset state.
    // Previously resetVoterLogin() fired before navigate(), wiping success = true
    // and causing the navigation to never trigger.
    LaunchedEffect(state.success) {
        if (state.success) {
            navController.navigate(Screen.Ballot.route) {
                // ✅ Remove VoterLogin from back stack — back button won't return here
                popUpTo(Screen.VoterLogin.route) { inclusive = true }
            }
            vm.resetVoterLogin()
        }
    }

    Scaffold(
        topBar = {
            EduVoteTopBar("Cast Your Vote", onBack = { navController.popBackStack() })
        },
        containerColor = Navy
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Navy, Color(0xFF0D1629))))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🗳️", fontSize = 48.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(
                "Access Your Ballot",
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )
            Text(
                "Enter your credentials to vote.",
                color = MutedColor,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 6.dp, bottom = 28.dp)
            )

            // Phase warnings
            if (state.phase == ElectionPhase.REGISTRATION) {
                AlertBanner(
                    "⏳ Voting has not opened yet. Please wait for the administrator.",
                    AlertType.WARNING
                )
                Spacer(Modifier.height(16.dp))
            }
            if (state.phase == ElectionPhase.CLOSED) {
                AlertBanner(
                    "🏁 Voting has ended. Results are being tallied.",
                    AlertType.INFO
                )
                Spacer(Modifier.height(16.dp))
            }

            state.error?.let {
                AlertBanner(it, AlertType.ERROR)
                Spacer(Modifier.height(16.dp))
            }

            EduVoteTextField(
                value = admNo,
                onValueChange = { admNo = it.trim() }, // ✅ trim whitespace
                label = "Admission Number",
                placeholder = "e.g. ADM/2021/001",
                leadingIcon = Icons.Default.Badge
            )
            Spacer(Modifier.height(16.dp))

            EduVoteTextField(
                value = fullName,
                onValueChange = { fullName = it }, // name may have spaces, don't trim mid-type
                label = "Full Name (as registered)",
                placeholder = "Enter your full name",
                leadingIcon = Icons.Default.Person
            )

            Spacer(Modifier.height(20.dp))

            AlertBanner(
                "🔒 You can only vote once. Once submitted, your ballot is final and locked.",
                AlertType.INFO
            )

            Spacer(Modifier.height(24.dp))

            PrimaryButton(
                text = if (state.isLoading) "Verifying…" else "Access Ballot →",
                onClick = {
                    // ✅ trim fullName on submit (not during typing, to allow spaces)
                    if (!state.isLoading) vm.voterLogin(admNo.trim(), fullName.trim())
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = state.phase == ElectionPhase.VOTING && !state.isLoading,
                isLoading = state.isLoading,
                icon = Icons.Default.ArrowForward
            )

            Spacer(Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Not registered? ", color = MutedColor, fontSize = 13.sp)
                TextButton(
                    onClick = { navController.navigate(Screen.Register.route) },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        "Register first →",
                        color = Accent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}