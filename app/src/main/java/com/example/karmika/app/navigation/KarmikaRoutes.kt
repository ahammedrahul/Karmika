package com.example.karmika.app.navigation

sealed class KarmikaRoute(
    val route: String
) {

    // =====================================================
    // AUTHENTICATION
    // =====================================================

    data object Splash : KarmikaRoute("splash")

    data object Login : KarmikaRoute("login")

    data object ForgotPassword : KarmikaRoute("forgot-password")

    data object Register : KarmikaRoute("register")

    data object Otp : KarmikaRoute("otp")

    data object Onboarding : KarmikaRoute("onboarding")


    // =====================================================
    // COMMON ONBOARDING
    // =====================================================

    data object ProfileStep :
        KarmikaRoute("onboarding/profile")


    // =====================================================
    // CUSTOMER
    // =====================================================

    data object CustomerOnboarding :
        KarmikaRoute("customer/onboarding")

    data object CustomerHome :
        KarmikaRoute("customer/home")

    data object CustomerSearch :
        KarmikaRoute("customer/search")

    data object CustomerBooking :
        KarmikaRoute("customer/booking")

    data object CustomerProfile :
        KarmikaRoute("customer/profile")

    data object SavedCompanies :
        KarmikaRoute("customer/saved-companies")

    data object CustomerPayments :
        KarmikaRoute("customer/payments")

    data object CustomerNotifications :
        KarmikaRoute("customer/notifications")

    data object AccountSettings :
        KarmikaRoute("customer/account-settings")

    data object AppPreferences :
        KarmikaRoute("customer/app-preferences")

    data object NotificationPreferences :
        KarmikaRoute("customer/notification-preferences")

    data object CustomerHelpSupport :
        KarmikaRoute("customer/help-support")

    data object CustomerPrivacyPolicy :
        KarmikaRoute("customer/privacy-policy")

    data object CustomerTermsConditions :
        KarmikaRoute("customer/terms-conditions")

    data object CustomerAccountSecurity :
        KarmikaRoute("customer/account-security")

    data object CustomerApp :
        KarmikaRoute("customer")


    // =====================================================
    // CUSTOMER SERVICE BOOKING FLOW
    // =====================================================

    data object CustomerServices :
        KarmikaRoute("customer/services/{categoryId}") {

        fun createRoute(categoryId: String): String {
            return "customer/services/$categoryId"
        }
    }

    data object ServiceCompanies :
        KarmikaRoute("customer/service-companies/{serviceId}") {

        fun createRoute(serviceId: String): String {
            return "customer/service-companies/$serviceId"
        }
    }

    data object CustomerServiceDetails :
        KarmikaRoute("customer/service-details/{serviceId}") {

        fun createRoute(serviceId: String): String {
            return "customer/service-details/$serviceId"
        }
    }

    data object CustomerBookingForm :
        KarmikaRoute("customer/booking-form/{serviceId}?companyName={companyName}&serviceName={serviceName}") {

        fun createRoute(
            serviceId: String,
            companyName: String = "Apex Cooperative Services Ltd",
            serviceName: String = "Residential Electrical Repair & Wiring"
        ): String {
            val encodedCompany = java.net.URLEncoder.encode(companyName, "UTF-8")
            val encodedService = java.net.URLEncoder.encode(serviceName, "UTF-8")
            return "customer/booking-form/$serviceId?companyName=$encodedCompany&serviceName=$encodedService"
        }
    }

    data object CustomerBookingConfirmation :
        KarmikaRoute("customer/booking-confirmation")


    // =====================================================
    // WORKER
    // =====================================================

    data object WorkerOnboarding :
        KarmikaRoute("worker/onboarding")

    data object WorkerHome :
        KarmikaRoute("worker/home")

    data object WorkerJobs :
        KarmikaRoute("worker/jobs")

    data object WorkerEarnings :
        KarmikaRoute("worker/earnings")

    data object WorkerMessages :
        KarmikaRoute("worker/messages")

    data object WorkerProfile :
        KarmikaRoute("worker/profile")

    data object WorkerNotifications :
        KarmikaRoute("worker/notifications")

    data object WorkerDocuments :
        KarmikaRoute("worker/documents")

    data object WorkerVerification :
        KarmikaRoute("worker/verification")

    data object WorkerHelpSupport :
        KarmikaRoute("worker/help-support")


    // =====================================================
    // COMPANY
    // =====================================================

    data object CompanyOnboarding :
        KarmikaRoute("company/onboarding")

    data object CompanyDashboard :
        KarmikaRoute("company/dashboard")

    data object CompanyWorkers :
        KarmikaRoute("company/workers")

    data object CompanyJobs :
        KarmikaRoute("company/jobs")

    data object CompanyProfile :
        KarmikaRoute("company/profile")


    // =====================================================
    // FUTURE ADMIN
    // =====================================================

    data object AdminDashboard :
        KarmikaRoute("admin/dashboard")

    data object SuperAdminDashboard :
        KarmikaRoute("super-admin/dashboard")
}
