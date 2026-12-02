package com.example.rtconnect.data.network

import com.google.gson.annotations.SerializedName

data class FamilyDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("kk_number")
    val kkNumber: String,

    @SerializedName("head_of_family_name")
    val headOfFamilyName: String,

    @SerializedName("address_block")
    val addressBlock: String,

    @SerializedName("rt_rw")
    val rtRw: String? = "006/004",

    @SerializedName("economic_status")
    val economicStatus: String = "REGULER", // REGULER, SUBSIDI, PENGUSAHA

    @SerializedName("member_count")
    val memberCount: Int = 1,

    @SerializedName("phone_number")
    val phoneNumber: String,

    @SerializedName("is_active")
    val isActive: Boolean = true,

    @SerializedName("custom_tarif_nominal")
    val customTarifNominal: Long? = null,

    @SerializedName("catatan_tarif")
    val catatanTarif: String? = null,

    @SerializedName("created_at")
    val createdAt: String? = null,

    @SerializedName("updated_at")
    val updatedAt: String? = null
)

data class WasteCategoryDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("name")
    val name: String,

    @SerializedName("amount")
    val amount: Double,

    @SerializedName("description")
    val description: String? = null,

    @SerializedName("is_active")
    val isActive: Boolean = true
)

data class ReportDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("reporter_id")
    val reporterId: String? = null,

    @SerializedName("family_id")
    val familyId: String? = null,

    @SerializedName("title")
    val title: String,

    @SerializedName("category")
    val category: String, // SAMPAH, KEKERINGAN, KEAMANAN, KEBERSIHAN, LAINNYA

    @SerializedName("description")
    val description: String,

    @SerializedName("location")
    val location: String,

    @SerializedName("photo_url")
    val photoUrl: String? = null,

    @SerializedName("status")
    val status: String = "BARU", // BARU, DIPROSES, SELESAI, DITOLAK

    @SerializedName("created_at")
    val createdAt: String? = null
)

data class AnnouncementDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("author_id")
    val authorId: String? = null,

    @SerializedName("title")
    val title: String,

    @SerializedName("content")
    val content: String,

    @SerializedName("event_date")
    val eventDate: String? = null,

    @SerializedName("event_time")
    val eventTime: String? = null,

    @SerializedName("location")
    val location: String? = null,

    @SerializedName("photo_url")
    val photoUrl: String? = null,

    @SerializedName("is_important")
    val isImportant: Boolean = false,

    @SerializedName("is_published")
    val isPublished: Boolean = true
)

data class WasteBillDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("family_id")
    val familyId: String? = null,

    @SerializedName("category_id")
    val categoryId: String? = null,

    @SerializedName("period_month")
    val periodMonth: Int,

    @SerializedName("period_year")
    val periodYear: Int,

    @SerializedName("amount")
    val amount: Double,

    @SerializedName("due_date")
    val dueDate: String,

    @SerializedName("status")
    val status: String = "BELUM_DIBAYAR"
)

data class PaymentDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("bill_id")
    val billId: String? = null,

    @SerializedName("family_id")
    val familyId: String? = null,

    @SerializedName("merchant_order_id")
    val merchantOrderId: String,

    @SerializedName("amount")
    val amount: Double,

    @SerializedName("payment_method")
    val paymentMethod: String,

    @SerializedName("status")
    val status: String = "LUNAS",

    @SerializedName("payment_date")
    val paymentDate: String? = null,

    @SerializedName("receipt_image_url")
    val receiptImageUrl: String? = null
)

data class SocialAssistanceProgramDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("name")
    val name: String,

    @SerializedName("period")
    val period: String,

    @SerializedName("criteria")
    val criteria: String,

    @SerializedName("quota")
    val quota: Int = 0,

    @SerializedName("is_active")
    val isActive: Boolean = true
)

data class SocialAssistanceRecipientDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("program_id")
    val programId: String,

    @SerializedName("family_id")
    val familyId: String,

    @SerializedName("disbursement_status")
    val disbursementStatus: String = "TERDAFTAR",

    @SerializedName("disbursed_at")
    val disbursedAt: String? = null,

    @SerializedName("notes")
    val notes: String? = null
)

data class SignUpRequest(
    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String,

    @SerializedName("data")
    val data: Map<String, @JvmSuppressWildcards Any?>? = null
)

data class SignUpResponse(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("email")
    val email: String? = null,

    @SerializedName("role")
    val role: String? = null
)

data class SignInRequest(
    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String
)

data class SignInResponse(
    @SerializedName("access_token")
    val accessToken: String? = null,

    @SerializedName("token_type")
    val tokenType: String? = null,

    @SerializedName("expires_in")
    val expiresIn: Int? = null,

    @SerializedName("refresh_token")
    val refreshToken: String? = null,

    @SerializedName("user")
    val user: SupabaseUserDto? = null
)

data class SupabaseUserDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("email")
    val email: String? = null,

    @SerializedName("role")
    val role: String? = null,

    @SerializedName("user_metadata")
    val userMetadata: Map<String, @JvmSuppressWildcards Any?>? = null
)

data class RefreshTokenRequest(
    @SerializedName("refresh_token")
    val refreshToken: String
)

data class NotificationDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("user_id")
    val userId: String? = null,

    @SerializedName("title")
    val title: String,

    @SerializedName("body")
    val body: String,

    @SerializedName("type")
    val type: String = "ADMINISTRASI",

    @SerializedName("reference_id")
    val referenceId: String? = null,

    @SerializedName("is_read")
    val isRead: Boolean = false,

    @SerializedName("priority")
    val priority: String? = "LOW",

    @SerializedName("category")
    val category: String? = "ADMINISTRASI",

    @SerializedName("actor_name")
    val actorName: String? = null,

    @SerializedName("for_admin")
    val forAdmin: Boolean? = true,

    @SerializedName("created_at")
    val createdAt: String? = null
)

data class ActivityLogDto(
    @SerializedName("id")
    val id: String? = null,

    @SerializedName("admin_id")
    val adminId: String? = null,

    @SerializedName("action")
    val action: String,

    @SerializedName("target_table")
    val targetTable: String,

    @SerializedName("target_id")
    val targetId: String? = null,

    @SerializedName("actor_name")
    val actorName: String? = null,

    @SerializedName("category")
    val category: String? = "ADMINISTRASI",

    @SerializedName("priority")
    val priority: String? = "LOW",

    @SerializedName("description")
    val description: String? = null,

    @SerializedName("before_data")
    val beforeData: String? = null,

    @SerializedName("after_data")
    val afterData: String? = null,

    @SerializedName("details")
    val details: Map<String, @JvmSuppressWildcards Any?>? = null,

    @SerializedName("created_at")
    val createdAt: String? = null
)
