package com.example.karmika.data.auth.remote.request

data class CompanyOnboardingRequest(
    val role: String = "company",
    val organizationName: String,
    val organizationType: String,
    val companyDescription: String? = null,
    val companyLogo: String? = null,
    val website: String? = null,
    val businessEmail: String,
    val businessPhone: String,
    val locations: List<CompanyLocationRequest>,
    val representative: CompanyRepresentativeRequest,
)

data class CompanyLocationRequest(
    val label: String,
    val address: AddressRequest,
)

data class CompanyRepresentativeRequest(
    val name: String,
    val designation: String,
    val phone: String? = null,
    val email: String? = null,
)
