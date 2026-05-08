package com.simatra.eduvote.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simatra.eduvote.data.models.*
import com.simatra.eduvote.data.repository.EduVoteRepository
import com.simatra.eduvote.data.repository.Result
import com.simatra.eduvote.utils.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LandingUiState(val phase: ElectionPhase = ElectionPhase.REGISTRATION, val status: ElectionStatus? = null, val isLoading: Boolean = true, val error: String? = null)
data class RegisterUiState(val isLoading: Boolean = false, val success: Boolean = false, val registeredVoter: Voter? = null, val error: String? = null)
data class VoterLoginUiState(val phase: ElectionPhase = ElectionPhase.REGISTRATION, val isLoading: Boolean = false, val success: Boolean = false, val error: String? = null)
data class BallotUiState(val isLoading: Boolean = true, val candidates: List<Candidate> = emptyList(), val positions: List<String> = emptyList(), val selections: Map<String, String> = emptyMap(), val isSubmitting: Boolean = false, val submitted: Boolean = false, val showConfirm: Boolean = false, val error: String? = null, val voterName: String = "", val voterAdm: String = "")
data class ResultsUiState(val isLoading: Boolean = true, val candidates: List<Candidate> = emptyList(), val positions: List<String> = emptyList(), val status: ElectionStatus? = null, val error: String? = null)
data class AdminLoginUiState(val isLoading: Boolean = false, val success: Boolean = false, val error: String? = null)

data class AdminUiState(
    val isLoading: Boolean = false,
    val voters: List<Voter> = emptyList(),
    val candidates: List<Candidate> = emptyList(),
    val positions: List<String> = emptyList(),
    val status: ElectionStatus? = null,
    val admins: List<AdminUser> = emptyList(),
    val error: String? = null,
    val successMsg: String? = null,
    val tab: AdminTab = AdminTab.OVERVIEW
)

enum class AdminTab { OVERVIEW, VOTERS, CANDIDATES, RESULTS, CONTROL, ADMINS }

@HiltViewModel
class EduVoteViewModel @Inject constructor(
    private val repository: EduVoteRepository,
    private val session: SessionManager
) : ViewModel() {

    val voterToken = session.voterToken.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val voterId    = session.voterId.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val voterName  = session.voterName.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val voterAdm   = session.voterAdm.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val adminToken = session.adminToken.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    // ── Landing ───────────────────────────────────────────────────────────────
    private val _landingState = MutableStateFlow(LandingUiState())
    val landingState: StateFlow<LandingUiState> = _landingState.asStateFlow()

    fun loadElectionStatus() {
        viewModelScope.launch {
            _landingState.update { it.copy(isLoading = true, error = null) }
            when (val r = repository.getElectionStatus()) {
                is Result.Success -> _landingState.update {
                    it.copy(isLoading = false, status = r.data, phase = ElectionPhase.fromValue(r.data.phase))
                }
                is Result.Error -> _landingState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    // ── Register ──────────────────────────────────────────────────────────────
    private val _registerState = MutableStateFlow(RegisterUiState())
    val registerState: StateFlow<RegisterUiState> = _registerState.asStateFlow()

    fun registerVoter(
        fullName: String,
        admissionNumber: String,
        email: String,
        course: String,
        year: String,
        school: String
    ) {
        viewModelScope.launch {
            _registerState.update { it.copy(isLoading = true, error = null) }
            when (val r = repository.registerVoter(
                RegisterRequest(fullName, admissionNumber, email, course, year, school)
            )) {
                is Result.Success -> _registerState.update {
                    it.copy(isLoading = false, success = true, registeredVoter = r.data)
                }
                is Result.Error -> _registerState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun resetRegister() { _registerState.value = RegisterUiState() }

    // ── Voter Login ───────────────────────────────────────────────────────────
    private val _voterLoginState = MutableStateFlow(VoterLoginUiState())
    val voterLoginState: StateFlow<VoterLoginUiState> = _voterLoginState.asStateFlow()

    fun voterLogin(admissionNumber: String, fullName: String) {
        viewModelScope.launch {
            _voterLoginState.update { it.copy(isLoading = true, error = null) }
            when (val r = repository.voterLogin(admissionNumber, fullName)) {
                is Result.Success -> {
                    val voter = r.data.voter
                    if (voter.hasVoted) {
                        _voterLoginState.update {
                            it.copy(isLoading = false, error = "You have already voted. Duplicate voting is not allowed.")
                        }
                    } else {
                        session.saveVoterSession(r.data.token, voter.id, voter.fullName, voter.admissionNumber)
                        _voterLoginState.update { it.copy(isLoading = false, success = true) }
                    }
                }
                is Result.Error -> _voterLoginState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun loadPhaseForLogin() {
        viewModelScope.launch {
            when (val r = repository.getElectionStatus()) {
                is Result.Success -> _voterLoginState.update {
                    it.copy(phase = ElectionPhase.fromValue(r.data.phase))
                }
                else -> {}
            }
        }
    }

    fun resetVoterLogin() { _voterLoginState.value = VoterLoginUiState() }

    // ── Ballot ────────────────────────────────────────────────────────────────
    private val _ballotState = MutableStateFlow(BallotUiState())
    val ballotState: StateFlow<BallotUiState> = _ballotState.asStateFlow()

    fun loadBallot() {
        viewModelScope.launch {
            _ballotState.update { it.copy(isLoading = true) }
            val name  = session.voterName.first() ?: ""
            val adm   = session.voterAdm.first()  ?: ""
            // ✅ FIX: Use voter token so backend filters candidates by school
            val token = session.voterToken.first() ?: ""

            when (val r = repository.getCandidatesForVoter(token)) {
                is Result.Success -> {
                    val positions = r.data.map { it.position }.distinct()
                    _ballotState.update {
                        it.copy(
                            isLoading = false,
                            candidates = r.data,
                            positions = positions,
                            voterName = name,
                            voterAdm = adm
                        )
                    }
                }
                is Result.Error -> _ballotState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun selectCandidate(position: String, candidateId: String) {
        _ballotState.update { it.copy(selections = it.selections + (position to candidateId), error = null) }
    }

    fun showConfirmDialog(show: Boolean) { _ballotState.update { it.copy(showConfirm = show) } }

    fun submitVote() {
        viewModelScope.launch {
            _ballotState.update { it.copy(isSubmitting = true, showConfirm = false) }
            val token = session.voterToken.first() ?: ""
            val vId   = session.voterId.first()    ?: ""
            when (val r = repository.castVote(token, vId, _ballotState.value.selections)) {
                is Result.Success -> {
                    session.clearVoterSession()
                    _ballotState.update { it.copy(isSubmitting = false, submitted = true) }
                }
                is Result.Error -> _ballotState.update { it.copy(isSubmitting = false, error = r.message) }
                else -> {}
            }
        }
    }

    // ── Results ───────────────────────────────────────────────────────────────
    private val _resultsState = MutableStateFlow(ResultsUiState())
    val resultsState: StateFlow<ResultsUiState> = _resultsState.asStateFlow()

    fun loadResults() {
        viewModelScope.launch {
            _resultsState.update { it.copy(isLoading = true) }
            when (val r = repository.getResults()) {
                is Result.Success -> {
                    val positions = r.data.candidates.map { it.position }.distinct()
                    _resultsState.update {
                        it.copy(
                            isLoading = false,
                            candidates = r.data.candidates,
                            positions = positions,
                            status = r.data.electionStatus
                        )
                    }
                }
                is Result.Error -> _resultsState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun startAutoRefreshResults() {
        viewModelScope.launch { while (true) { delay(10_000L); loadResults() } }
    }

    // ── Admin Login ───────────────────────────────────────────────────────────
    private val _adminLoginState = MutableStateFlow(AdminLoginUiState())
    val adminLoginState: StateFlow<AdminLoginUiState> = _adminLoginState.asStateFlow()

    fun adminLogin(username: String, password: String) {
        viewModelScope.launch {
            _adminLoginState.update { it.copy(isLoading = true, error = null) }
            when (val r = repository.adminLogin(username, password)) {
                is Result.Success -> {
                    session.saveAdminToken(r.data.token)
                    _adminLoginState.update { it.copy(isLoading = false, success = true) }
                }
                is Result.Error -> _adminLoginState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun resetAdminLogin() { _adminLoginState.value = AdminLoginUiState() }

    // ── Admin Dashboard ───────────────────────────────────────────────────────
    private val _adminState = MutableStateFlow(AdminUiState())
    val adminState: StateFlow<AdminUiState> = _adminState.asStateFlow()

    fun loadAdminData() {
        viewModelScope.launch {
            _adminState.update { it.copy(isLoading = true) }
            val token = session.adminToken.first() ?: return@launch
            when (val r = repository.getElectionStatus()) {
                is Result.Success -> _adminState.update { it.copy(status = r.data) }
                else -> {}
            }
            when (val r = repository.getAllVoters(token)) {
                is Result.Success -> _adminState.update { it.copy(voters = r.data) }
                else -> {}
            }
            when (val r = repository.getResults()) {
                is Result.Success -> {
                    val positions = r.data.candidates.map { it.position }.distinct()
                    _adminState.update { it.copy(candidates = r.data.candidates, positions = positions) }
                }
                else -> {}
            }
            when (val r = repository.getAdmins(token)) {
                is Result.Success -> _adminState.update { it.copy(admins = r.data) }
                else -> {}
            }
            _adminState.update { it.copy(isLoading = false) }
        }
    }

    fun setAdminTab(tab: AdminTab) { _adminState.update { it.copy(tab = tab) } }

    fun updatePhase(phase: ElectionPhase) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.updatePhase(token, phase.value)) {
                is Result.Success -> _adminState.update {
                    it.copy(isLoading = false, status = r.data, successMsg = "Phase updated to ${phase.value}")
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun resetElection() {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.resetElection(token)) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "Election reset successfully") }
                    loadAdminData()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun deleteVote(voterId: String) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.deleteVote(token, voterId)) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "Vote deleted successfully") }
                    loadAdminData()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun addCandidate(request: AddCandidateRequest) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.addCandidate(token, request)) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "${request.name} added successfully") }
                    loadAdminData()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun deleteCandidate(candidateId: String) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.deleteCandidate(token, candidateId)) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "Candidate removed") }
                    loadAdminData()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun loadAdmins() {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            when (val r = repository.getAdmins(token)) {
                is Result.Success -> _adminState.update { it.copy(admins = r.data) }
                is Result.Error   -> _adminState.update { it.copy(error = r.message) }
                else -> {}
            }
        }
    }

    fun addAdmin(username: String, password: String) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            if (_adminState.value.admins.size >= 5) {
                _adminState.update { it.copy(error = "Maximum of 5 admins allowed") }
                return@launch
            }
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.addAdmin(token, AddAdminRequest(username, password))) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "Admin '$username' added") }
                    loadAdmins()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun deleteAdmin(adminId: String) {
        viewModelScope.launch {
            val token = session.adminToken.first() ?: return@launch
            _adminState.update { it.copy(isLoading = true) }
            when (val r = repository.deleteAdmin(token, adminId)) {
                is Result.Success -> {
                    _adminState.update { it.copy(isLoading = false, successMsg = "Admin removed") }
                    loadAdmins()
                }
                is Result.Error -> _adminState.update { it.copy(isLoading = false, error = r.message) }
                else -> {}
            }
        }
    }

    fun adminLogout() {
        viewModelScope.launch {
            session.clearAdminToken()
            _adminLoginState.value = AdminLoginUiState()
            _adminState.value = AdminUiState()
        }
    }

    fun clearAdminMessages() { _adminState.update { it.copy(error = null, successMsg = null) } }
}