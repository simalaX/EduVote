package com.simatra.eduvote.data.api

import com.simatra.eduvote.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface EduVoteApiService {

    // ─── Election ─────────────────────────────────────────────────────────────
    @GET("election/status/")
    suspend fun getElectionStatus(): Response<ApiResponse<ElectionStatus>>

    // ✅ FIX: getCandidates now sends voter token so backend can filter by school
    @GET("election/candidates/")
    suspend fun getCandidates(
        @Header("Authorization") token: String = ""
    ): Response<ApiResponse<List<Candidate>>>

    @GET("election/results/")
    suspend fun getResults(): Response<ApiResponse<ResultsResponse>>

    // ─── Voter ────────────────────────────────────────────────────────────────
    @POST("voters/register/")
    suspend fun registerVoter(@Body request: RegisterRequest): Response<ApiResponse<Voter>>

    @POST("voters/login/")
    suspend fun voterLogin(@Body request: VoterLoginRequest): Response<ApiResponse<VoterLoginResponse>>

    @POST("votes/cast/")
    suspend fun castVote(
        @Header("Authorization") token: String,
        @Body request: CastVoteRequest
    ): Response<ApiResponse<Unit>>

    // ─── Admin ────────────────────────────────────────────────────────────────
    @POST("admin/login/")
    suspend fun adminLogin(@Body request: AdminLoginRequest): Response<ApiResponse<AdminLoginResponse>>

    @GET("admin/voters/")
    suspend fun getAllVoters(@Header("Authorization") token: String): Response<ApiResponse<List<Voter>>>

    @PUT("admin/election/phase/")
    suspend fun updatePhase(
        @Header("Authorization") token: String,
        @Body request: PhaseUpdateRequest
    ): Response<ApiResponse<ElectionStatus>>

    @DELETE("admin/election/reset/")
    suspend fun resetElection(@Header("Authorization") token: String): Response<ApiResponse<Unit>>

    @DELETE("admin/votes/{voter_id}/")
    suspend fun deleteVote(
        @Header("Authorization") token: String,
        @Path("voter_id") voterId: String
    ): Response<ApiResponse<Unit>>

    @POST("admin/candidates/")
    suspend fun addCandidate(
        @Header("Authorization") token: String,
        @Body request: AddCandidateRequest
    ): Response<ApiResponse<Candidate>>

    @DELETE("admin/candidates/{candidate_id}/")
    suspend fun deleteCandidate(
        @Header("Authorization") token: String,
        @Path("candidate_id") candidateId: String
    ): Response<ApiResponse<Unit>>

    @GET("admin/admins/")
    suspend fun getAdmins(@Header("Authorization") token: String): Response<ApiResponse<List<AdminUser>>>

    @POST("admin/admins/")
    suspend fun addAdmin(
        @Header("Authorization") token: String,
        @Body request: AddAdminRequest
    ): Response<ApiResponse<AdminUser>>

    @DELETE("admin/admins/{admin_id}/")
    suspend fun deleteAdmin(
        @Header("Authorization") token: String,
        @Path("admin_id") adminId: String
    ): Response<ApiResponse<Unit>>
}