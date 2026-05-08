package com.simatra.eduvote.data.api;

import com.simatra.eduvote.data.models.*;
import retrofit2.Response;
import retrofit2.http.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ.\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0019J.\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001b\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0019J.\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001d\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0019J*\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010 J*\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010 J*\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001f0\u00040\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010 J\u001a\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010&J\u001a\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010&J$\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00040\u00032\b\b\u0001\u0010\b\u001a\u00020*H\u00a7@\u00a2\u0006\u0002\u0010+J$\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010 J.\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020.H\u00a7@\u00a2\u0006\u0002\u0010/J$\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00040\u00032\b\b\u0001\u0010\b\u001a\u000202H\u00a7@\u00a2\u0006\u0002\u00103\u00a8\u00064"}, d2 = {"Lcom/simatra/eduvote/data/api/EduVoteApiService;", "", "addAdmin", "Lretrofit2/Response;", "Lcom/simatra/eduvote/data/models/ApiResponse;", "Lcom/simatra/eduvote/data/models/AdminUser;", "token", "", "request", "Lcom/simatra/eduvote/data/models/AddAdminRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/AddAdminRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCandidate", "Lcom/simatra/eduvote/data/models/Candidate;", "Lcom/simatra/eduvote/data/models/AddCandidateRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/AddCandidateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminLogin", "Lcom/simatra/eduvote/data/models/AdminLoginResponse;", "Lcom/simatra/eduvote/data/models/AdminLoginRequest;", "(Lcom/simatra/eduvote/data/models/AdminLoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "castVote", "", "Lcom/simatra/eduvote/data/models/CastVoteRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/CastVoteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAdmin", "adminId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCandidate", "candidateId", "deleteVote", "voterId", "getAdmins", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllVoters", "Lcom/simatra/eduvote/data/models/Voter;", "getCandidates", "getElectionStatus", "Lcom/simatra/eduvote/data/models/ElectionStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResults", "Lcom/simatra/eduvote/data/models/ResultsResponse;", "registerVoter", "Lcom/simatra/eduvote/data/models/RegisterRequest;", "(Lcom/simatra/eduvote/data/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetElection", "updatePhase", "Lcom/simatra/eduvote/data/models/PhaseUpdateRequest;", "(Ljava/lang/String;Lcom/simatra/eduvote/data/models/PhaseUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voterLogin", "Lcom/simatra/eduvote/data/models/VoterLoginResponse;", "Lcom/simatra/eduvote/data/models/VoterLoginRequest;", "(Lcom/simatra/eduvote/data/models/VoterLoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface EduVoteApiService {
    
    @retrofit2.http.GET(value = "election/status/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getElectionStatus(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.ElectionStatus>>> $completion);
    
    @retrofit2.http.GET(value = "election/candidates/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCandidates(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<java.util.List<com.simatra.eduvote.data.models.Candidate>>>> $completion);
    
    @retrofit2.http.GET(value = "election/results/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getResults(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.ResultsResponse>>> $completion);
    
    @retrofit2.http.POST(value = "voters/register/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registerVoter(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.Voter>>> $completion);
    
    @retrofit2.http.POST(value = "voters/login/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object voterLogin(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.VoterLoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.VoterLoginResponse>>> $completion);
    
    @retrofit2.http.POST(value = "votes/cast/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object castVote(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.CastVoteRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<kotlin.Unit>>> $completion);
    
    @retrofit2.http.POST(value = "admin/login/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object adminLogin(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AdminLoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.AdminLoginResponse>>> $completion);
    
    @retrofit2.http.GET(value = "admin/voters/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllVoters(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<java.util.List<com.simatra.eduvote.data.models.Voter>>>> $completion);
    
    @retrofit2.http.PUT(value = "admin/election/phase/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updatePhase(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.PhaseUpdateRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.ElectionStatus>>> $completion);
    
    @retrofit2.http.DELETE(value = "admin/election/reset/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resetElection(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<kotlin.Unit>>> $completion);
    
    @retrofit2.http.DELETE(value = "admin/votes/{voter_id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteVote(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "voter_id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String voterId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<kotlin.Unit>>> $completion);
    
    @retrofit2.http.POST(value = "admin/candidates/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addCandidate(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AddCandidateRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.Candidate>>> $completion);
    
    @retrofit2.http.DELETE(value = "admin/candidates/{candidate_id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCandidate(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "candidate_id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String candidateId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<kotlin.Unit>>> $completion);
    
    @retrofit2.http.GET(value = "admin/admins/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAdmins(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<java.util.List<com.simatra.eduvote.data.models.AdminUser>>>> $completion);
    
    @retrofit2.http.POST(value = "admin/admins/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addAdmin(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.simatra.eduvote.data.models.AddAdminRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<com.simatra.eduvote.data.models.AdminUser>>> $completion);
    
    @retrofit2.http.DELETE(value = "admin/admins/{admin_id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAdmin(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "admin_id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String adminId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.simatra.eduvote.data.models.ApiResponse<kotlin.Unit>>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}