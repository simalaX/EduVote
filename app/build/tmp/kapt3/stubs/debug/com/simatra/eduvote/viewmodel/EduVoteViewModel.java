package com.simatra.eduvote.viewmodel;

import androidx.lifecycle.ViewModel;
import com.simatra.eduvote.data.models.*;
import com.simatra.eduvote.data.repository.EduVoteRepository;
import com.simatra.eduvote.data.repository.Result;
import com.simatra.eduvote.utils.SessionManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001dJ\u000e\u00105\u001a\u0002022\u0006\u00106\u001a\u000207J\u0016\u00108\u001a\u0002022\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001dJ\u0006\u00109\u001a\u000202J\u0006\u0010:\u001a\u000202J\u000e\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020\u001dJ\u000e\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020\u001dJ\u000e\u0010?\u001a\u0002022\u0006\u0010)\u001a\u00020\u001dJ\u0006\u0010@\u001a\u000202J\u0006\u0010A\u001a\u000202J\u0006\u0010B\u001a\u000202J\u0006\u0010C\u001a\u000202J\u0006\u0010D\u001a\u000202J\u0006\u0010E\u001a\u000202J6\u0010F\u001a\u0002022\u0006\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020\u001dJ\u0006\u0010M\u001a\u000202J\u0006\u0010N\u001a\u000202J\u0006\u0010O\u001a\u000202J\u0006\u0010P\u001a\u000202J\u0016\u0010Q\u001a\u0002022\u0006\u0010R\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u001dJ\u000e\u0010S\u001a\u0002022\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u0002022\u0006\u0010W\u001a\u00020XJ\u0006\u0010Y\u001a\u000202J\u0006\u0010Z\u001a\u000202J\u000e\u0010[\u001a\u0002022\u0006\u0010\\\u001a\u00020]J\u0016\u0010^\u001a\u0002022\u0006\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020\u001dR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0019\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R\u0019\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0019\u00a8\u0006_"}, d2 = {"Lcom/simatra/eduvote/viewmodel/EduVoteViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/simatra/eduvote/data/repository/EduVoteRepository;", "session", "Lcom/simatra/eduvote/utils/SessionManager;", "(Lcom/simatra/eduvote/data/repository/EduVoteRepository;Lcom/simatra/eduvote/utils/SessionManager;)V", "_adminLoginState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/simatra/eduvote/viewmodel/AdminLoginUiState;", "_adminState", "Lcom/simatra/eduvote/viewmodel/AdminUiState;", "_ballotState", "Lcom/simatra/eduvote/viewmodel/BallotUiState;", "_landingState", "Lcom/simatra/eduvote/viewmodel/LandingUiState;", "_registerState", "Lcom/simatra/eduvote/viewmodel/RegisterUiState;", "_resultsState", "Lcom/simatra/eduvote/viewmodel/ResultsUiState;", "_voterLoginState", "Lcom/simatra/eduvote/viewmodel/VoterLoginUiState;", "adminLoginState", "Lkotlinx/coroutines/flow/StateFlow;", "getAdminLoginState", "()Lkotlinx/coroutines/flow/StateFlow;", "adminState", "getAdminState", "adminToken", "", "getAdminToken", "ballotState", "getBallotState", "landingState", "getLandingState", "registerState", "getRegisterState", "resultsState", "getResultsState", "voterAdm", "getVoterAdm", "voterId", "getVoterId", "voterLoginState", "getVoterLoginState", "voterName", "getVoterName", "voterToken", "getVoterToken", "addAdmin", "", "username", "password", "addCandidate", "request", "Lcom/simatra/eduvote/data/models/AddCandidateRequest;", "adminLogin", "adminLogout", "clearAdminMessages", "deleteAdmin", "adminId", "deleteCandidate", "candidateId", "deleteVote", "loadAdminData", "loadAdmins", "loadBallot", "loadElectionStatus", "loadPhaseForLogin", "loadResults", "registerVoter", "fullName", "admissionNumber", "email", "course", "year", "school", "resetAdminLogin", "resetElection", "resetRegister", "resetVoterLogin", "selectCandidate", "position", "setAdminTab", "tab", "Lcom/simatra/eduvote/viewmodel/AdminTab;", "showConfirmDialog", "show", "", "startAutoRefreshResults", "submitVote", "updatePhase", "phase", "Lcom/simatra/eduvote/data/models/ElectionPhase;", "voterLogin", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class EduVoteViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.simatra.eduvote.data.repository.EduVoteRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.simatra.eduvote.utils.SessionManager session = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> voterToken = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> voterId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> voterName = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> voterAdm = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> adminToken = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.LandingUiState> _landingState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.LandingUiState> landingState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.RegisterUiState> _registerState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.RegisterUiState> registerState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.VoterLoginUiState> _voterLoginState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.VoterLoginUiState> voterLoginState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.BallotUiState> _ballotState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.BallotUiState> ballotState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.ResultsUiState> _resultsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.ResultsUiState> resultsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.AdminLoginUiState> _adminLoginState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.AdminLoginUiState> adminLoginState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.simatra.eduvote.viewmodel.AdminUiState> _adminState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.AdminUiState> adminState = null;
    
    @javax.inject.Inject()
    public EduVoteViewModel(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.repository.EduVoteRepository repository, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.utils.SessionManager session) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVoterToken() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVoterId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVoterName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getVoterAdm() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getAdminToken() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.LandingUiState> getLandingState() {
        return null;
    }
    
    public final void loadElectionStatus() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.RegisterUiState> getRegisterState() {
        return null;
    }
    
    public final void registerVoter(@org.jetbrains.annotations.NotNull()
    java.lang.String fullName, @org.jetbrains.annotations.NotNull()
    java.lang.String admissionNumber, @org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String course, @org.jetbrains.annotations.NotNull()
    java.lang.String year, @org.jetbrains.annotations.NotNull()
    java.lang.String school) {
    }
    
    public final void resetRegister() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.VoterLoginUiState> getVoterLoginState() {
        return null;
    }
    
    public final void voterLogin(@org.jetbrains.annotations.NotNull()
    java.lang.String admissionNumber, @org.jetbrains.annotations.NotNull()
    java.lang.String fullName) {
    }
    
    public final void loadPhaseForLogin() {
    }
    
    public final void resetVoterLogin() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.BallotUiState> getBallotState() {
        return null;
    }
    
    public final void loadBallot() {
    }
    
    public final void selectCandidate(@org.jetbrains.annotations.NotNull()
    java.lang.String position, @org.jetbrains.annotations.NotNull()
    java.lang.String candidateId) {
    }
    
    public final void showConfirmDialog(boolean show) {
    }
    
    public final void submitVote() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.ResultsUiState> getResultsState() {
        return null;
    }
    
    public final void loadResults() {
    }
    
    public final void startAutoRefreshResults() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.AdminLoginUiState> getAdminLoginState() {
        return null;
    }
    
    public final void adminLogin(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
    }
    
    public final void resetAdminLogin() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.simatra.eduvote.viewmodel.AdminUiState> getAdminState() {
        return null;
    }
    
    public final void loadAdminData() {
    }
    
    public final void setAdminTab(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.viewmodel.AdminTab tab) {
    }
    
    public final void updatePhase(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.ElectionPhase phase) {
    }
    
    public final void resetElection() {
    }
    
    public final void deleteVote(@org.jetbrains.annotations.NotNull()
    java.lang.String voterId) {
    }
    
    public final void addCandidate(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AddCandidateRequest request) {
    }
    
    public final void deleteCandidate(@org.jetbrains.annotations.NotNull()
    java.lang.String candidateId) {
    }
    
    public final void loadAdmins() {
    }
    
    public final void addAdmin(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
    }
    
    public final void deleteAdmin(@org.jetbrains.annotations.NotNull()
    java.lang.String adminId) {
    }
    
    public final void adminLogout() {
    }
    
    public final void clearAdminMessages() {
    }
}