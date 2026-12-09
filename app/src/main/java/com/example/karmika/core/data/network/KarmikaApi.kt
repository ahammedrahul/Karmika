package com.example.karmika.core.data.network

import com.example.karmika.data.auth.remote.request.CompanyOnboardingRequest
import com.example.karmika.data.auth.remote.request.LoginRequest
import com.example.karmika.data.auth.remote.request.SignupRequest
import com.example.karmika.data.auth.remote.request.UserOnboardingRequest
import com.example.karmika.data.auth.remote.response.CompanyOnboardingResponseData
import com.example.karmika.data.auth.remote.response.LoginData
import com.example.karmika.data.auth.remote.response.OnboardingStatusData
import com.example.karmika.data.auth.remote.response.SignupData
import com.example.karmika.data.auth.remote.response.UserOnboardingResponseData
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface KarmikaApi {

    @GET("api/v1/health")
    suspend fun getHealth(): ApiResponse<HealthData>

    @POST("api/v1/auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): ApiResponse<SignupData>

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): ApiResponse<LoginData>

    @GET("api/v1/onboarding/status")
    suspend fun getOnboardingStatus(): ApiResponse<OnboardingStatusData>

    @POST("api/v1/onboarding")
    suspend fun submitUserOnboarding(
        @Body request: UserOnboardingRequest
    ): ApiResponse<UserOnboardingResponseData>

    @POST("api/v1/onboarding")
    suspend fun submitCompanyOnboarding(
        @Body request: CompanyOnboardingRequest
    ): ApiResponse<CompanyOnboardingResponseData>
}
