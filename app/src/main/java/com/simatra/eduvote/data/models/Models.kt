package com.simatra.eduvote.data.models

import com.google.gson.annotations.SerializedName

// ─── Election Phase ──────────────────────────────────────────────────────────

enum class ElectionPhase(val value: String) {
    REGISTRATION("registration"),
    VOTING("voting"),
    CLOSED("closed");

    companion object {
        fun fromValue(v: String) = values().find { it.value == v } ?: REGISTRATION
    }
}

// ─── Voter ───────────────────────────────────────────────────────────────────

data class RegisterRequest(
    @SerializedName("full_name")        val fullName: String,
    @SerializedName("admission_number") val admissionNumber: String,
    @SerializedName("email")            val email: String,
    @SerializedName("course")           val course: String,
    @SerializedName("year")             val year: String,
    @SerializedName("school")           val school: String       // ✅ student's school
)

data class VoterLoginRequest(
    @SerializedName("admission_number") val admissionNumber: String,
    @SerializedName("full_name")        val fullName: String
)

data class Voter(
    @SerializedName("id")               val id: String,
    @SerializedName("full_name")        val fullName: String,
    @SerializedName("admission_number") val admissionNumber: String,
    @SerializedName("email")            val email: String,
    @SerializedName("course")           val course: String,
    @SerializedName("year")             val year: String,
    @SerializedName("school")           val school: String = "", // ✅ student's school
    @SerializedName("has_voted")        val hasVoted: Boolean,
    @SerializedName("voted_at")         val votedAt: String?
)

// ─── Candidate ───────────────────────────────────────────────────────────────

data class Candidate(
    @SerializedName("id")         val id: String,
    @SerializedName("position")   val position: String,
    @SerializedName("name")       val name: String,
    @SerializedName("manifesto")  val manifesto: String,
    @SerializedName("avatar")     val avatar: String,
    @SerializedName("votes")      val votes: Int = 0
)

// ─── Vote ────────────────────────────────────────────────────────────────────

data class CastVoteRequest(
    @SerializedName("voter_id")   val voterId: String,
    @SerializedName("selections") val selections: Map<String, String>  // position -> candidateId
)

// ─── Admin ───────────────────────────────────────────────────────────────────

data class AdminLoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

data class AdminLoginResponse(
    @SerializedName("token")   val token: String,
    @SerializedName("message") val message: String? = null
)

data class PhaseUpdateRequest(
    @SerializedName("phase") val phase: String
)

data class AdminUser(
    val id: String,
    val username: String,
    val isSuperAdmin: Boolean = false
)

data class AddAdminRequest(
    val username: String,
    val password: String
)

// position is fully built before sending, e.g.:
// positionType="School Representative", school="School of Engineering"
// → position = "School Representative - School of Engineering"
data class AddCandidateRequest(
    val name: String,
    val position: String,
    val manifesto: String,
    val avatar: String = "🎓"
)

// ─── Generic Responses ───────────────────────────────────────────────────────

data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String? = null,
    @SerializedName("data")    val data: T? = null
)

data class ElectionStatus(
    @SerializedName("phase")           val phase: String,
    @SerializedName("total_voters")    val totalVoters: Int,
    @SerializedName("voted_count")     val votedCount: Int,
    @SerializedName("turnout_percent") val turnoutPercent: Int
)

data class VoterLoginResponse(
    @SerializedName("voter") val voter: Voter,
    @SerializedName("token") val token: String? = null
)

data class ResultsResponse(
    @SerializedName("candidates")      val candidates: List<Candidate>,
    @SerializedName("election_status") val electionStatus: ElectionStatus
)