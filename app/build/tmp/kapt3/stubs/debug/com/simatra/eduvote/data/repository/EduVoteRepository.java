package com.simatra.eduvote.data.repository;

import com.simatra.eduvote.data.api.EduVoteApiService;
import com.simatra.eduvote.data.models.*;
import kotlinx.coroutines.Dispatchers;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015J8\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015J$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015J$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015J\"\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\"0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010#J\"\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\"0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010#J\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\"0\u0006H\u0086@\u00a2\u0006\u0002\u0010\'J\"\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\"0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010#J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0006H\u0086@\u00a2\u0006\u0002\u0010\'J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0006H\u0086@\u00a2\u0006\u0002\u0010\'J\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0006\u0010\n\u001a\u00020.H\u0086@\u00a2\u0006\u0002\u0010/J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010#J$\u00101\u001a\b\u0012\u0004\u0012\u00020*0\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015J$\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00062\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2 = {"Lcom/simatra/eduvote/data/repository/EduVoteRepository;", "", "api", "Lcom/simatra/eduvote/data/api/EduVoteApiService;", "(Lcom/simatra/eduvote/data/api/EduVoteApiService;)V", "addAdmin", "Lcom/simatra/eduvote/data/repository/Result;", "Lcom/simatra/eduvote/data/models/AdminUser;", "token", "", "request", "Lcom/simatra/eduvote/data/models/AddAdminRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/AddAdminRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCandidate", "Lcom/simatra/eduvote/data/models/Candidate;", "Lcom/simatra/eduvote/data/models/AddCandidateRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/AddCandidateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminLogin", "Lcom/simatra/eduvote/data/models/AdminLoginResponse;", "username", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "castVote", "", "voterId", "selections", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAdmin", "adminId", "deleteCandidate", "candidateId", "deleteVote", "getAdmins", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllVoters", "Lcom/simatra/eduvote/data/models/Voter;", "getCandidates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCandidatesForVoter", "getElectionStatus", "Lcom/simatra/eduvote/data/models/ElectionStatus;", "getResults", "Lcom/simatra/eduvote/data/models/ResultsResponse;", "registerVoter", "Lcom/simatra/eduvote/data/models/RegisterRequest;", "(Lcom/simatra/eduvote/data/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetElection", "updatePhase", "phase", "voterLogin", "Lcom/simatra/eduvote/data/models/VoterLoginResponse;", "admissionNumber", "fullName", "app_debug"})
public final class EduVoteRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.simatra.eduvote.data.api.EduVoteApiService api = null;
    
    @javax.inject.Inject()
    public EduVoteRepository(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.api.EduVoteApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getElectionStatus(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.ElectionStatus>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCandidates(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<? extends java.util.List<com.simatra.eduvote.data.models.Candidate>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCandidatesForVoter(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<? extends java.util.List<com.simatra.eduvote.data.models.Candidate>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getResults(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.ResultsResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object registerVoter(@org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.Voter>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object voterLogin(@org.jetbrains.annotations.NotNull()
    java.lang.String admissionNumber, @org.jetbrains.annotations.NotNull()
    java.lang.String fullName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.VoterLoginResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object castVote(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String voterId, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> selections, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object adminLogin(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.AdminLoginResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAllVoters(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<? extends java.util.List<com.simatra.eduvote.data.models.Voter>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updatePhase(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String phase, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.ElectionStatus>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resetElection(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteVote(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String voterId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCandidate(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AddCandidateRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.Candidate>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteCandidate(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String candidateId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAdmins(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<? extends java.util.List<com.simatra.eduvote.data.models.AdminUser>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addAdmin(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AddAdminRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<com.simatra.eduvote.data.models.AdminUser>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteAdmin(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String adminId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.simatra.eduvote.data.repository.Result<kotlin.Unit>> $completion) {
        return null;
    }
}