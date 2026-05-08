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
import com.simatra.eduvote.data.models.*
import com.simatra.eduvote.navigation.Screen
import com.simatra.eduvote.ui.components.*
import com.simatra.eduvote.ui.theme.*
import com.simatra.eduvote.viewmodel.AdminTab
import com.simatra.eduvote.viewmodel.EduVoteViewModel
import java.util.Calendar

// ─── MUST Schools ─────────────────────────────────────────────────────────────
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

// ─── MUST Position Types ──────────────────────────────────────────────────────
// ALL positions now require a school — each school elects its own reps
private val MUST_POSITIONS = listOf(
    "Men's Representative",
    "Women's Representative",
    "School Representative"
)

// ─── Candidate avatar options ─────────────────────────────────────────────────
private val AVATARS = listOf("🎓","👨‍🎓","👩‍🎓","🧑‍🎓","⭐","🏆","💪","🌟","🎯","🦁","🦅","🌍")

@Composable
fun AdminScreen(
    navController: NavController,
    vm: EduVoteViewModel = hiltViewModel()
) {
    val state        by vm.adminState.collectAsState()
    val adminToken   by vm.adminToken.collectAsState()
    var showReset    by remember { mutableStateOf(false) }
    var searchQuery  by remember { mutableStateOf("") }
    var tokenChecked by remember { mutableStateOf(false) }
    val currentYear  = remember { Calendar.getInstance().get(Calendar.YEAR) }

    LaunchedEffect(adminToken) {
        if (adminToken != null) { tokenChecked = true; vm.loadAdminData() }
        else if (tokenChecked) { navController.navigate(Screen.AdminLogin.route) { popUpTo(0) } }
    }

    if (showReset) {
        Dialog(onDismissRequest = { showReset = false }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, BorderColor)) {
                Column(modifier = Modifier.padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("⚠️", fontSize = 40.sp)
                    Spacer(Modifier.height(10.dp))
                    Text("Reset Election?", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    Text("This deletes ALL voters and votes. Candidates are kept. Cannot be undone.",
                        color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { showReset = false }, Modifier.weight(1f))
                        DangerButton("Yes, Reset", { vm.resetElection(); showReset = false }, Modifier.weight(1f))
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            EduVoteTopBar(
                title = "Admin Panel — MUST $currentYear",
                onBack = null,
                actions = {
                    IconButton(onClick = { vm.loadAdminData() }) { Icon(Icons.Default.Refresh, "Refresh", tint = MutedColor) }
                    IconButton(onClick = { vm.adminLogout(); navController.navigate(Screen.Landing.route) { popUpTo(0) } }) {
                        Icon(Icons.Default.Logout, "Logout", tint = MutedColor)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = NavyMid, tonalElevation = 0.dp) {
                listOf(
                    Triple(AdminTab.OVERVIEW,   "Overview",   Icons.Default.Dashboard),
                    Triple(AdminTab.VOTERS,     "Voters",     Icons.Default.Group),
                    Triple(AdminTab.CANDIDATES, "Candidates", Icons.Default.People),
                    Triple(AdminTab.RESULTS,    "Results",    Icons.Default.BarChart),
                    Triple(AdminTab.CONTROL,    "Control",    Icons.Default.Settings),
                    Triple(AdminTab.ADMINS,     "Admins",     Icons.Default.AdminPanelSettings)
                ).forEach { (tab, label, icon) ->
                    NavigationBarItem(
                        selected = state.tab == tab,
                        onClick  = { vm.setAdminTab(tab) },
                        icon     = { Icon(icon, null) },
                        label    = { Text(label, fontSize = 9.sp) },
                        colors   = NavigationBarItemDefaults.colors(
                            selectedIconColor = Accent, selectedTextColor = Accent,
                            indicatorColor = Color(0x1AF59E0B),
                            unselectedIconColor = MutedColor, unselectedTextColor = MutedColor
                        )
                    )
                }
            }
        },
        containerColor = Navy
    ) { padding ->
        if (!tokenChecked || state.isLoading) { LoadingScreen("Loading dashboard…"); return@Scaffold }

        state.successMsg?.let {
            LaunchedEffect(it) { kotlinx.coroutines.delay(3000); vm.clearAdminMessages() }
        }

        Column(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Navy, NavyLight))).padding(padding)) {
            state.error?.let { AlertBanner(it, AlertType.ERROR) }
            state.successMsg?.let { AlertBanner(it, AlertType.SUCCESS) }
            when (state.tab) {
                AdminTab.OVERVIEW   -> OverviewTab(state.status)
                AdminTab.VOTERS     -> VotersTab(state.voters, searchQuery, onSearch = { searchQuery = it }, vm = vm)
                AdminTab.CANDIDATES -> CandidatesTab(state.candidates, vm)
                AdminTab.RESULTS    -> ResultsTab(state.positions, state.candidates)
                AdminTab.CONTROL    -> ControlTab(state.status, vm, onReset = { showReset = true })
                AdminTab.ADMINS     -> AdminsTab(state.admins, vm)
            }
        }
    }
}

// ─── Overview Tab ─────────────────────────────────────────────────────────────
@Composable
private fun OverviewTab(status: ElectionStatus?) {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Overview", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(bottom = 20.dp))
        status?.let { s ->
            val turnout = s.turnoutPercent
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("👥", "${s.totalVoters}", "Registered", BlueColor, Modifier.weight(1f))
                StatCard("🗳️", "${s.votedCount}", "Voted", GreenColor, Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("⏳", "${s.totalVoters - s.votedCount}", "Pending", Accent, Modifier.weight(1f))
                StatCard("📈", "$turnout%", "Turnout", AccentLight, Modifier.weight(1f))
            }
            Spacer(Modifier.height(20.dp))
            EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Voter Turnout", fontWeight = FontWeight.SemiBold)
                    Text("$turnout%", color = Accent, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                EduVoteProgressBar(progress = turnout / 100f, height = 12)
                Spacer(Modifier.height(8.dp))
                Text("${s.votedCount} of ${s.totalVoters} voters have voted", color = MutedColor, fontSize = 12.sp)
            }
            Spacer(Modifier.height(20.dp))
            EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                Text("Phase", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 12.dp))
                val phase = ElectionPhase.fromValue(s.phase)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(s.phase.replaceFirstChar { it.uppercaseChar() }, color = WhiteColor)
                    when (phase) {
                        ElectionPhase.REGISTRATION -> EduVoteBadge("Registration", BadgeType.YELLOW)
                        ElectionPhase.VOTING       -> EduVoteBadge("Voting Live", BadgeType.GREEN)
                        ElectionPhase.CLOSED       -> EduVoteBadge("Closed", BadgeType.BLUE)
                    }
                }
            }
        }
    }
}

// ─── Voters Tab ───────────────────────────────────────────────────────────────
@Composable
private fun VotersTab(voters: List<Voter>, search: String, onSearch: (String) -> Unit, vm: EduVoteViewModel) {
    var voterToDelete by remember { mutableStateOf<Voter?>(null) }
    voterToDelete?.let { voter ->
        Dialog(onDismissRequest = { voterToDelete = null }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, RedColor)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🗑️", fontSize = 36.sp); Spacer(Modifier.height(10.dp))
                    Text("Delete Suspicious Vote?", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text("Delete vote cast by:\n${voter.fullName}\n(${voter.admissionNumber})\n\nVoter record is kept.", color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { voterToDelete = null }, Modifier.weight(1f))
                        DangerButton("Delete Vote", { vm.deleteVote(voter.id); voterToDelete = null }, Modifier.weight(1f))
                    }
                }
            }
        }
    }
    val filtered = voters.filter { it.fullName.contains(search, ignoreCase = true) || it.admissionNumber.contains(search, ignoreCase = true) || it.email.contains(search, ignoreCase = true) }
    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp)) {
        Text("Voters (${voters.size})", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(value = search, onValueChange = onSearch, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("🔍 Search name, adm. no, email…", color = MutedColor, fontSize = 13.sp) },
            singleLine = true, shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(focusedTextColor = WhiteColor, unfocusedTextColor = WhiteColor,
                focusedBorderColor = Accent, unfocusedBorderColor = BorderColor,
                unfocusedContainerColor = Color(0x0DFFFFFF), focusedContainerColor = Color(0x0DF59E0B))
        )
        Spacer(Modifier.height(12.dp))
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            if (filtered.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { Text("No voters found.", color = MutedColor) }
            } else {
                filtered.forEachIndexed { idx, voter -> VoterRow(idx + 1, voter, onDeleteVote = { voterToDelete = voter }); EduDivider() }
            }
        }
    }
}

@Composable
private fun VoterRow(index: Int, voter: Voter, onDeleteVote: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("$index", color = MutedColor, fontSize = 12.sp, modifier = Modifier.width(24.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(voter.fullName, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(voter.admissionNumber, color = Accent, fontSize = 12.sp)
            Text(voter.email, color = MutedColor, fontSize = 11.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            if (voter.hasVoted) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    EduVoteBadge("✅ Voted", BadgeType.GREEN)
                    IconButton(onClick = onDeleteVote, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.DeleteForever, contentDescription = "Delete suspicious vote", tint = RedColor, modifier = Modifier.size(18.dp))
                    }
                }
            } else { EduVoteBadge("⏳ Pending", BadgeType.YELLOW) }
            Text("Y${voter.year} • ${voter.course}", color = MutedColor, fontSize = 10.sp, modifier = Modifier.padding(top = 2.dp))
        }
    }
}

// ─── Candidates Tab ───────────────────────────────────────────────────────────
// ✅ ALL positions now have school selector (Men's Rep, Women's Rep, School Rep)
@Composable
private fun CandidatesTab(candidates: List<Candidate>, vm: EduVoteViewModel) {
    var showAddDialog     by remember { mutableStateOf(false) }
    var candidateToDelete by remember { mutableStateOf<Candidate?>(null) }
    var candidateName     by remember { mutableStateOf("") }
    var manifesto         by remember { mutableStateOf("") }
    var selectedPosition  by remember { mutableStateOf(MUST_POSITIONS[0]) }
    var selectedSchool    by remember { mutableStateOf(MUST_SCHOOLS[0]) }
    var selectedAvatar    by remember { mutableStateOf(AVATARS[0]) }
    var positionExpanded  by remember { mutableStateOf(false) }
    var schoolExpanded    by remember { mutableStateOf(false) }

    // ✅ ALL positions include school — builds full position string
    val fullPosition = "$selectedPosition - $selectedSchool"

    if (showAddDialog) {
        Dialog(onDismissRequest = { showAddDialog = false; candidateName = ""; manifesto = "" }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, BorderColor)) {
                Column(modifier = Modifier.padding(24.dp).verticalScroll(rememberScrollState())) {
                    Text("➕ Add Candidate", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(16.dp))

                    EduVoteTextField(value = candidateName, onValueChange = { candidateName = it },
                        label = "Full Name", placeholder = "e.g. John Mwangi", leadingIcon = Icons.Default.Person)
                    Spacer(Modifier.height(12.dp))

                    // Position dropdown
                    Text("Position Type", color = MutedColor, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
                    Box {
                        OutlinedButton(onClick = { positionExpanded = true }, modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, if (positionExpanded) Accent else BorderColor)) {
                            Text(selectedPosition, color = WhiteColor, modifier = Modifier.weight(1f))
                            Icon(Icons.Default.ArrowDropDown, null, tint = MutedColor)
                        }
                        DropdownMenu(expanded = positionExpanded, onDismissRequest = { positionExpanded = false }, modifier = Modifier.background(NavyLight)) {
                            MUST_POSITIONS.forEach { pos ->
                                DropdownMenuItem(text = { Text(pos, color = WhiteColor) }, onClick = { selectedPosition = pos; positionExpanded = false })
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))

                    // ✅ School dropdown — shown for ALL positions
                    Text("School / Faculty", color = MutedColor, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
                    Box {
                        OutlinedButton(onClick = { schoolExpanded = true }, modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp), border = BorderStroke(1.dp, if (schoolExpanded) Accent else BorderColor)) {
                            Text(selectedSchool, color = WhiteColor, modifier = Modifier.weight(1f), fontSize = 13.sp)
                            Icon(Icons.Default.ArrowDropDown, null, tint = MutedColor)
                        }
                        DropdownMenu(expanded = schoolExpanded, onDismissRequest = { schoolExpanded = false }, modifier = Modifier.background(NavyLight)) {
                            MUST_SCHOOLS.forEach { school ->
                                DropdownMenuItem(text = { Text(school, color = WhiteColor, fontSize = 13.sp) }, onClick = { selectedSchool = school; schoolExpanded = false })
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))

                    // Preview full position
                    Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0x1AF59E0B)).padding(10.dp)) {
                        Text("📌 $fullPosition", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(Modifier.height(12.dp))

                    EduVoteTextField(value = manifesto, onValueChange = { manifesto = it },
                        label = "Manifesto / Tagline", placeholder = "e.g. Advocating for student welfare", leadingIcon = Icons.Default.Description)
                    Spacer(Modifier.height(12.dp))

                    Text("Avatar", color = MutedColor, fontSize = 12.sp, modifier = Modifier.padding(bottom = 8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AVATARS.take(6).forEach { emoji ->
                            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp))
                                .background(if (selectedAvatar == emoji) Color(0x2AF59E0B) else Color(0x0DFFFFFF))
                                .border(1.dp, if (selectedAvatar == emoji) Accent else BorderColor, RoundedCornerShape(8.dp))
                                .clickable { selectedAvatar = emoji }, contentAlignment = Alignment.Center) {
                                Text(emoji, fontSize = 20.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AVATARS.drop(6).forEach { emoji ->
                            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp))
                                .background(if (selectedAvatar == emoji) Color(0x2AF59E0B) else Color(0x0DFFFFFF))
                                .border(1.dp, if (selectedAvatar == emoji) Accent else BorderColor, RoundedCornerShape(8.dp))
                                .clickable { selectedAvatar = emoji }, contentAlignment = Alignment.Center) {
                                Text(emoji, fontSize = 20.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { showAddDialog = false; candidateName = ""; manifesto = "" }, Modifier.weight(1f))
                        PrimaryButton(
                            text = "Add Candidate",
                            onClick = {
                                if (candidateName.isNotBlank() && manifesto.isNotBlank()) {
                                    vm.addCandidate(AddCandidateRequest(name = candidateName.trim(), position = fullPosition, manifesto = manifesto.trim(), avatar = selectedAvatar))
                                    showAddDialog = false; candidateName = ""; manifesto = ""
                                    selectedPosition = MUST_POSITIONS[0]; selectedSchool = MUST_SCHOOLS[0]; selectedAvatar = AVATARS[0]
                                }
                            },
                            modifier = Modifier.weight(1f), icon = Icons.Default.PersonAdd
                        )
                    }
                }
            }
        }
    }

    candidateToDelete?.let { candidate ->
        Dialog(onDismissRequest = { candidateToDelete = null }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, RedColor)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🗑️", fontSize = 36.sp); Spacer(Modifier.height(10.dp))
                    Text("Remove Candidate?", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(8.dp))
                    Text("Remove ${candidate.avatar} ${candidate.name}\nfrom ${candidate.position}?", color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { candidateToDelete = null }, Modifier.weight(1f))
                        DangerButton("Remove", { vm.deleteCandidate(candidate.id); candidateToDelete = null }, Modifier.weight(1f))
                    }
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("Candidates", style = MaterialTheme.typography.headlineLarge)
                Text("${candidates.size} candidate(s)", color = MutedColor, fontSize = 12.sp)
            }
            PrimaryButton(text = "Add", onClick = { showAddDialog = true }, icon = Icons.Default.PersonAdd, modifier = Modifier.height(40.dp))
        }
        Spacer(Modifier.height(16.dp))

        // ✅ Group by SCHOOL first, then by position within each school
        val bySchool = candidates.groupBy { candidate ->
            // Extract school from position string e.g. "Men's Representative - School of Engineering"
            val parts = candidate.position.split(" - ")
            if (parts.size >= 2) parts.last() else "General"
        }.toSortedMap()

        if (bySchool.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 48.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎓", fontSize = 48.sp); Spacer(Modifier.height(12.dp))
                    Text("No candidates yet.", color = MutedColor, fontWeight = FontWeight.SemiBold)
                    Text("Tap 'Add' to register candidates.", color = MutedColor, fontSize = 12.sp)
                }
            }
        } else {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                bySchool.forEach { (school, schoolCandidates) ->
                    // School header
                    Box(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp).clip(RoundedCornerShape(10.dp))
                        .background(Color(0x15F59E0B)).border(1.dp, Color(0x30F59E0B), RoundedCornerShape(10.dp)).padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🏫", fontSize = 16.sp)
                            Spacer(Modifier.width(8.dp))
                            Text(school, color = Accent, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(Modifier.weight(1f))
                            Text("${schoolCandidates.size} candidate(s)", color = MutedColor, fontSize = 11.sp)
                        }
                    }

                    // Group by position type within school
                    val byPosition = schoolCandidates.groupBy { it.position.split(" - ").first() }
                    byPosition.forEach { (posType, posCandidates) ->
                        Text(posType, color = MutedColor, fontSize = 12.sp, fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(start = 4.dp, top = 8.dp, bottom = 4.dp))
                        posCandidates.forEach { candidate ->
                            CandidateRow(candidate = candidate, onDelete = { candidateToDelete = candidate })
                            EduDivider()
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}

@Composable
private fun CandidateRow(candidate: Candidate, onDelete: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(candidate.avatar, fontSize = 28.sp, modifier = Modifier.padding(end = 12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(candidate.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = WhiteColor)
            Text(candidate.manifesto, color = MutedColor, fontSize = 12.sp, maxLines = 1)
        }
        IconButton(onClick = onDelete) { Icon(Icons.Default.DeleteForever, contentDescription = "Remove candidate", tint = RedColor) }
    }
}

// ─── Results Tab ──────────────────────────────────────────────────────────────
@Composable
private fun ResultsTab(positions: List<String>, candidates: List<Candidate>) {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Results", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(bottom = 20.dp))
        positions.forEach { pos ->
            val pCandidates = candidates.filter { it.position == pos }
            val totalVotes  = pCandidates.sumOf { it.votes }
            val sorted      = pCandidates.sortedByDescending { it.votes }
            EduVoteCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(pos, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
                    Text("$totalVotes votes", color = MutedColor, fontSize = 12.sp)
                }
                EduDivider(modifier = Modifier.padding(bottom = 12.dp))
                sorted.forEachIndexed { idx, c ->
                    val pct = if (totalVotes > 0) (c.votes.toFloat() / totalVotes) else 0f
                    val isLeader = idx == 0 && c.votes > 0
                    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isLeader) "🥇" else if (idx == 1) "🥈" else "🥉", fontSize = 16.sp, modifier = Modifier.width(28.dp))
                        Text(c.avatar, fontSize = 16.sp, modifier = Modifier.width(28.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(c.name, fontWeight = if (isLeader) FontWeight.Bold else FontWeight.Normal, color = if (isLeader) WhiteColor else MutedColor, fontSize = 13.sp, modifier = Modifier.weight(1f))
                                Text("${(pct * 100).toInt()}%", color = if (isLeader) Accent else MutedColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            Spacer(Modifier.height(4.dp))
                            EduVoteProgressBar(progress = pct, gradient = isLeader)
                            Text("${c.votes} votes", color = MutedColor, fontSize = 10.sp)
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

// ─── Control Tab ──────────────────────────────────────────────────────────────
@Composable
private fun ControlTab(status: ElectionStatus?, vm: EduVoteViewModel, onReset: () -> Unit) {
    val currentPhase = status?.let { ElectionPhase.fromValue(it.phase) } ?: ElectionPhase.REGISTRATION
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Phase Management", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(bottom = 8.dp))
        Text("Control which phase is active.", color = MutedColor, fontSize = 13.sp, modifier = Modifier.padding(bottom = 20.dp))
        listOf(
            Triple(ElectionPhase.REGISTRATION, "📋 Registration Phase", "Students can register. Voting is closed."),
            Triple(ElectionPhase.VOTING,       "🗳️ Voting Phase",       "Registration closes. Students can now vote."),
            Triple(ElectionPhase.CLOSED,       "🏁 Closed",             "Election is over. No more votes accepted.")
        ).forEach { (phase, label, desc) ->
            val isActive = phase == currentPhase
            Box(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp).clip(RoundedCornerShape(12.dp))
                .background(if (isActive) Color(0x0AF59E0B) else Color(0x06FFFFFF))
                .border(2.dp, if (isActive) Accent else BorderColor, RoundedCornerShape(12.dp)).padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(label, fontWeight = FontWeight.Bold, color = if (isActive) Accent else WhiteColor, fontSize = 14.sp)
                        Text(desc, color = MutedColor, fontSize = 12.sp, modifier = Modifier.padding(top = 2.dp))
                    }
                    if (isActive) EduVoteBadge("Active", BadgeType.YELLOW)
                    else TextButton(onClick = { vm.updatePhase(phase) }) { Text("Activate", color = MutedColor, fontSize = 12.sp) }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        EduDivider()
        Spacer(Modifier.height(20.dp))
        Text("Danger Zone", color = RedColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(Modifier.height(4.dp))
        Text("Resets voters and votes. Candidates are kept for reuse.", color = MutedColor, fontSize = 12.sp, modifier = Modifier.padding(bottom = 16.dp))
        DangerButton("🔄 Reset Election (Keep Candidates)", onReset, modifier = Modifier.fillMaxWidth())
    }
}

// ─── Admins Tab ───────────────────────────────────────────────────────────────
@Composable
private fun AdminsTab(admins: List<AdminUser>, vm: EduVoteViewModel) {
    var showAddDialog by remember { mutableStateOf(false) }
    var adminToDelete by remember { mutableStateOf<AdminUser?>(null) }
    var newUsername   by remember { mutableStateOf("") }
    var newPassword   by remember { mutableStateOf("") }

    if (showAddDialog) {
        Dialog(onDismissRequest = { showAddDialog = false; newUsername = ""; newPassword = "" }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, BorderColor)) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("➕ Add Admin", style = MaterialTheme.typography.headlineSmall); Spacer(Modifier.height(16.dp))
                    EduVoteTextField(value = newUsername, onValueChange = { newUsername = it }, label = "Username", placeholder = "e.g. @Jane1998#", leadingIcon = Icons.Default.Person)
                    Spacer(Modifier.height(12.dp))
                    EduVoteTextField(value = newPassword, onValueChange = { newPassword = it }, label = "Password", placeholder = "Min. 6 characters", isPassword = true, leadingIcon = Icons.Default.Lock)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { showAddDialog = false; newUsername = ""; newPassword = "" }, Modifier.weight(1f))
                        PrimaryButton(text = "Add Admin", onClick = {
                            if (newUsername.isNotBlank() && newPassword.length >= 6) { vm.addAdmin(newUsername, newPassword); showAddDialog = false; newUsername = ""; newPassword = "" }
                        }, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }

    adminToDelete?.let { admin ->
        Dialog(onDismissRequest = { adminToDelete = null }) {
            Surface(shape = RoundedCornerShape(16.dp), color = NavyLight, border = BorderStroke(1.dp, RedColor)) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("⚠️", fontSize = 36.sp); Spacer(Modifier.height(10.dp))
                    Text("Remove Admin?", style = MaterialTheme.typography.headlineSmall); Spacer(Modifier.height(8.dp))
                    Text("Remove '${admin.username}' from admin access?", color = MutedColor, fontSize = 13.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("Cancel", { adminToDelete = null }, Modifier.weight(1f))
                        DangerButton("Remove", { vm.deleteAdmin(admin.id); adminToDelete = null }, Modifier.weight(1f))
                    }
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column { Text("Admin Management", style = MaterialTheme.typography.headlineLarge); Text("${admins.size}/5 admins", color = MutedColor, fontSize = 12.sp) }
            if (admins.size < 5) PrimaryButton(text = "Add", onClick = { showAddDialog = true }, icon = Icons.Default.PersonAdd, modifier = Modifier.height(40.dp))
        }
        Spacer(Modifier.height(16.dp))
        EduVoteCard(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Admin Slots", fontWeight = FontWeight.SemiBold); Text("${admins.size} of 5", color = Accent, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))
            EduVoteProgressBar(progress = admins.size / 5f, height = 8); Spacer(Modifier.height(6.dp))
            if (admins.size >= 5) Text("⚠️ Maximum admins reached.", color = Accent, fontSize = 11.sp)
            else Text("${5 - admins.size} slot(s) remaining", color = MutedColor, fontSize = 11.sp)
        }
        Spacer(Modifier.height(16.dp))
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            if (admins.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { Text("No additional admins added yet.", color = MutedColor) }
            } else {
                admins.forEachIndexed { idx, admin -> AdminRow(idx + 1, admin, onDelete = { adminToDelete = admin }); EduDivider() }
            }
        }
    }
}

@Composable
private fun AdminRow(index: Int, admin: AdminUser, onDelete: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(Color(0x1AF59E0B)).border(1.dp, Color(0x40F59E0B), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
            Text("$index", color = Accent, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(admin.username, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = WhiteColor)
            Text(if (admin.isSuperAdmin) "Super Admin" else "Admin", color = MutedColor, fontSize = 12.sp)
        }
        if (!admin.isSuperAdmin) IconButton(onClick = onDelete) { Icon(Icons.Default.PersonRemove, contentDescription = "Remove admin", tint = RedColor) }
        else EduVoteBadge("Owner", BadgeType.YELLOW)
    }
}