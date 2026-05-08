package com.simatra.eduvote.data.repository

import com.simatra.eduvote.data.api.EduVoteApiService
import com.simatra.eduvote.data.models.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

@Singleton
class EduVoteRepository @Inject constructor(private val api: EduVoteApiService) {

    // ─── Election ──────────────────────────────────────────────────────────────
    suspend fun getElectionStatus(): Result<ElectionStatus> = withContext(Dispatchers.IO) {
        try {
            val r = api.getElectionStatus()
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch election status")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    // ✅ FIX: getCandidates WITHOUT token — used by admin/public views (all candidates)
    suspend fun getCandidates(): Result<List<Candidate>> = withContext(Dispatchers.IO) {
        try {
            val r = api.getCandidates()
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch candidates")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    // ✅ FIX: getCandidatesForVoter WITH token — used by BallotScreen (school-filtered)
    suspend fun getCandidatesForVoter(token: String): Result<List<Candidate>> = withContext(Dispatchers.IO) {
        try {
            val r = api.getCandidates("Bearer $token")
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch ballot")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun getResults(): Result<ResultsResponse> = withContext(Dispatchers.IO) {
        try {
            val r = api.getResults()
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch results")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    // ─── Voter ────────────────────────────────────────────────────────────────
    suspend fun registerVoter(request: RegisterRequest): Result<Voter> = withContext(Dispatchers.IO) {
        try {
            val r = api.registerVoter(request)
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Registration failed")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun voterLogin(admissionNumber: String, fullName: String): Result<VoterLoginResponse> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.voterLogin(VoterLoginRequest(admissionNumber, fullName))
                if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
                else Result.Error(r.body()?.message ?: "Login failed")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun castVote(token: String, voterId: String, selections: Map<String, String>): Result<Unit> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.castVote("Bearer $token", CastVoteRequest(voterId, selections))
                if (r.isSuccessful && r.body()?.success == true) Result.Success(Unit)
                else Result.Error(r.body()?.message ?: "Failed to cast vote")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    // ─── Admin ────────────────────────────────────────────────────────────────
    suspend fun adminLogin(username: String, password: String): Result<AdminLoginResponse> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.adminLogin(AdminLoginRequest(username, password))
                if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
                else Result.Error(r.body()?.message ?: "Invalid credentials")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun getAllVoters(token: String): Result<List<Voter>> = withContext(Dispatchers.IO) {
        try {
            val r = api.getAllVoters("Bearer $token")
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch voters")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun updatePhase(token: String, phase: String): Result<ElectionStatus> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.updatePhase("Bearer $token", PhaseUpdateRequest(phase))
                if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
                else Result.Error(r.body()?.message ?: "Failed to update phase")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun resetElection(token: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val r = api.resetElection("Bearer $token")
            if (r.isSuccessful && r.body()?.success == true) Result.Success(Unit)
            else Result.Error(r.body()?.message ?: "Failed to reset election")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun deleteVote(token: String, voterId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val r = api.deleteVote("Bearer $token", voterId)
            if (r.isSuccessful && r.body()?.success == true) Result.Success(Unit)
            else Result.Error(r.body()?.message ?: "Failed to delete vote")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun addCandidate(token: String, request: AddCandidateRequest): Result<Candidate> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.addCandidate("Bearer $token", request)
                if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
                else Result.Error(r.body()?.message ?: "Failed to add candidate")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun deleteCandidate(token: String, candidateId: String): Result<Unit> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.deleteCandidate("Bearer $token", candidateId)
                if (r.isSuccessful && r.body()?.success == true) Result.Success(Unit)
                else Result.Error(r.body()?.message ?: "Failed to delete candidate")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun getAdmins(token: String): Result<List<AdminUser>> = withContext(Dispatchers.IO) {
        try {
            val r = api.getAdmins("Bearer $token")
            if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
            else Result.Error(r.body()?.message ?: "Failed to fetch admins")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }

    suspend fun addAdmin(token: String, request: AddAdminRequest): Result<AdminUser> =
        withContext(Dispatchers.IO) {
            try {
                val r = api.addAdmin("Bearer $token", request)
                if (r.isSuccessful && r.body()?.success == true) Result.Success(r.body()!!.data!!)
                else Result.Error(r.body()?.message ?: "Failed to add admin")
            } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
        }

    suspend fun deleteAdmin(token: String, adminId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val r = api.deleteAdmin("Bearer $token", adminId)
            if (r.isSuccessful && r.body()?.success == true) Result.Success(Unit)
            else Result.Error(r.body()?.message ?: "Failed to remove admin")
        } catch (e: Exception) { Result.Error("Network error: ${e.localizedMessage}") }
    }
}