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

// ─── MUST Schools (same list as AdminScreen) ──────────────────────────────────
private val MUST_SCHOOLS = listOf(
    "School of Engineering",
    "School of Business & Economics",
    "School of Computing & Informatics",
    "School of Agriculture & Food Science",
    "School of Pure & Applied Sciences",
    "School of Education",
    "School of Health Sciences",
    "School of Environmental Studies"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state   by vm.registerState.collectAsState()
    val landing by vm.landingState.collectAsState()

    LaunchedEffect(Unit) { vm.loadElectionStatus() }

    var fullName      by remember { mutableStateOf("") }
    var admNo         by remember { mutableStateOf("") }
    var email         by remember { mutableStateOf("") }
    var course        by remember { mutableStateOf("") }
    var year          by remember { mutableStateOf("") }
    var school        by remember { mutableStateOf("") }
    var yearExpanded  by remember { mutableStateOf(false) }
    var schoolExpanded by remember { mutableStateOf(false) }

    val phaseBlocked = landing.phase != ElectionPhase.REGISTRATION

    Scaffold(
        topBar = {
            EduVoteTopBar(
                title = "Voter Registration",
                onBack = {
                    navController.navigate(Screen.Landing.route) {
                        popUpTo(Screen.Landing.route) { inclusive = false }
                    }
                }
            )
        },
        containerColor = Navy
    ) { padding ->

        if (phaseBlocked && !state.success) {
            PhaseBlockedScreen(
                message = if (landing.phase == ElectionPhase.VOTING)
                    "Voting is currently in progress. Registration is now closed."
                else "The election is over. Registration is closed.",
                onBack = { navController.navigate(Screen.Landing.route) { popUpTo(0) } }
            )
            return@Scaffold
        }

        if (state.success) {
            SuccessScreen(
                voterName = state.registeredVoter?.fullName ?: fullName,
                admNo = state.registeredVoter?.admissionNumber ?: admNo,
                school = school,
                onBack = {
                    vm.resetRegister()
                    navController.navigate(Screen.Landing.route) { popUpTo(0) }
                },
                onRegisterAnother = {
                    vm.resetRegister()
                    fullName = ""; admNo = ""; email = ""; course = ""; year = ""; school = ""
                }
            )
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Navy, NavyLight)))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("📋", fontSize = 40.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text("Register to Vote", style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
            Text(
                "Use your admission number as your unique voter ID.",
                color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 6.dp, bottom = 24.dp)
            )

            state.error?.let {
                AlertBanner(it, AlertType.ERROR)
                Spacer(Modifier.height(16.dp))
            }

            // Full Name
            EduVoteTextField(value = fullName, onValueChange = { fullName = it },
                label = "Full Name", placeholder = "e.g. Alice Mwangi", leadingIcon = Icons.Default.Person)
            Spacer(Modifier.height(16.dp))

            // Admission Number
            EduVoteTextField(value = admNo, onValueChange = { admNo = it },
                label = "Admission Number", placeholder = "e.g. @Wes1996#", leadingIcon = Icons.Default.Badge)
            Spacer(Modifier.height(16.dp))

            // Email
            EduVoteTextField(value = email, onValueChange = { email = it },
                label = "Email Address", placeholder = "student@must.ac.ke", leadingIcon = Icons.Default.Email)
            Spacer(Modifier.height(16.dp))

            // Course
            EduVoteTextField(value = course, onValueChange = { course = it },
                label = "Course / Department", placeholder = "e.g. Computer Science", leadingIcon = Icons.Default.School)
            Spacer(Modifier.height(16.dp))

            // ✅ School dropdown — determines which ballot candidates voter sees
            Text("SCHOOL / FACULTY", style = MaterialTheme.typography.labelSmall, color = MutedColor, modifier = Modifier.padding(bottom = 6.dp).align(Alignment.Start))
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = { schoolExpanded = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, if (schoolExpanded) Accent else BorderColor)
                ) {
                    Icon(Icons.Default.AccountBalance, null, tint = MutedColor, modifier = Modifier.padding(end = 8.dp))
                    Text(
                        if (school.isEmpty()) "Select your school" else school,
                        color = if (school.isEmpty()) MutedColor else WhiteColor,
                        modifier = Modifier.weight(1f),
                        fontSize = 14.sp
                    )
                    Icon(Icons.Default.ArrowDropDown, null, tint = MutedColor)
                }
                DropdownMenu(
                    expanded = schoolExpanded,
                    onDismissRequest = { schoolExpanded = false },
                    modifier = Modifier.background(NavyLight)
                ) {
                    MUST_SCHOOLS.forEach { s ->
                        DropdownMenuItem(
                            text = { Text(s, color = WhiteColor, fontSize = 13.sp) },
                            onClick = { school = s; schoolExpanded = false }
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))

            // Year of Study dropdown
            Text("YEAR OF STUDY", style = MaterialTheme.typography.labelSmall, color = MutedColor, modifier = Modifier.padding(bottom = 6.dp).align(Alignment.Start))
            ExposedDropdownMenuBox(expanded = yearExpanded, onExpandedChange = { yearExpanded = it }) {
                OutlinedTextField(
                    value = if (year.isEmpty()) "" else "Year $year",
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select year", color = MutedColor, fontSize = 14.sp) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(yearExpanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = WhiteColor, unfocusedTextColor = WhiteColor,
                        focusedBorderColor = Accent, unfocusedBorderColor = BorderColor,
                        unfocusedContainerColor = Color(0x0DFFFFFF), focusedContainerColor = Color(0x0DF59E0B)
                    )
                )
                ExposedDropdownMenu(expanded = yearExpanded, onDismissRequest = { yearExpanded = false }, modifier = Modifier.background(NavyLight)) {
                    listOf("1", "2", "3", "4").forEach { y ->
                        DropdownMenuItem(text = { Text("Year $y", color = WhiteColor) }, onClick = { year = y; yearExpanded = false })
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // School info banner
            if (school.isNotEmpty()) {
                AlertBanner("🏫 You will vote for candidates from $school.", AlertType.INFO)
                Spacer(Modifier.height(12.dp))
            }

            AlertBanner("🔒 Your admission number is your voter ID. Keep it safe — you'll need it to vote.", AlertType.INFO)
            Spacer(Modifier.height(20.dp))

            PrimaryButton(
                text = "Register as Voter",
                onClick = {
                    if (school.isEmpty()) return@PrimaryButton
                    vm.registerVoter(fullName, admNo, email, course, year, school)
                },
                modifier = Modifier.fillMaxWidth(),
                isLoading = state.isLoading,
                enabled = school.isNotEmpty() && year.isNotEmpty(),
                icon = Icons.Default.HowToReg
            )

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                Text("Already registered? ", color = MutedColor, fontSize = 13.sp)
                TextButton(onClick = { navController.navigate(Screen.VoterLogin.route) }, contentPadding = PaddingValues(0.dp)) {
                    Text("Go to Voting →", color = Accent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
private fun PhaseBlockedScreen(message: String, onBack: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Navy), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Text("🔒", fontSize = 48.sp); Spacer(Modifier.height(16.dp))
            Text("Registration Closed", style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(message, color = MutedColor, textAlign = TextAlign.Center)
            Spacer(Modifier.height(24.dp))
            SecondaryButton("Back to Home", onBack, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun SuccessScreen(voterName: String, admNo: String, school: String, onBack: () -> Unit, onRegisterAnother: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Navy).padding(32.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("✅", fontSize = 56.sp); Spacer(Modifier.height(16.dp))
            Text("Registered!", style = MaterialTheme.typography.displayMedium, color = GreenColor)
            Spacer(Modifier.height(8.dp))
            Text("Welcome, $voterName", color = WhiteColor, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text("Admission No: $admNo", color = Accent, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            if (school.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text("🏫 $school", color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
            }
            Spacer(Modifier.height(8.dp))
            Text("Keep your admission number safe — you'll need it to vote.", color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(24.dp))
            AlertBanner("🔒 Registration saved. Wait for voting to open.", AlertType.SUCCESS)
            Spacer(Modifier.height(24.dp))
            PrimaryButton("Back to Home", onBack, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Register Another", onRegisterAnother, modifier = Modifier.fillMaxWidth())
        }
    }
}