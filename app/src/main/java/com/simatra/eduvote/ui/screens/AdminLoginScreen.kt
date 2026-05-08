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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.simatra.eduvote.navigation.Screen
import com.simatra.eduvote.ui.components.*
import com.simatra.eduvote.ui.theme.*
import com.simatra.eduvote.viewmodel.EduVoteViewModel

@Composable
fun AdminLoginScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state by vm.adminLoginState.collectAsState()

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(state.success) {
        if (state.success) {
            navController.navigate(Screen.Admin.route) {
                popUpTo(Screen.AdminLogin.route) { inclusive = true }
            }
            vm.resetAdminLogin()
        }
    }

    Scaffold(
        topBar = {
            EduVoteTopBar(
                title = "Admin Dashboard",
                onBack = {
                    navController.navigate(Screen.Landing.route) {
                        popUpTo(Screen.Landing.route) { inclusive = false }
                    }
                }
            )
        },
        containerColor = Navy
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Navy, NavyLight)))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🛡️", fontSize = 52.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text(
                "Election Control Center",
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )
            Text(
                "MUST E-Voting System — Admin Access",
                color = MutedColor,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 6.dp, bottom = 32.dp)
            )

            state.error?.let {
                AlertBanner(it, AlertType.ERROR)
                Spacer(Modifier.height(16.dp))
            }

            // ✅ No trim — @Ken1995# has special chars, preserve exact input
            EduVoteTextField(
                value = username,
                onValueChange = { username = it },
                label = "Username",
                placeholder = "@Ken1995#",
                leadingIcon = Icons.Default.AdminPanelSettings
            )
            Spacer(Modifier.height(16.dp))

            EduVoteTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                placeholder = "••••••••",
                isPassword = true,
                leadingIcon = Icons.Default.Lock
            )

            Spacer(Modifier.height(28.dp))

            PrimaryButton(
                text = if (state.isLoading) "Signing in…" else "Login to Dashboard",
                onClick = {
                    if (!state.isLoading) vm.adminLogin(username, password)
                },
                modifier = Modifier.fillMaxWidth(),
                isLoading = state.isLoading,
                icon = Icons.Default.Shield
            )

            Spacer(Modifier.height(16.dp))
            Text(
                "Contact your system administrator for credentials",
                color = MutedColor,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}