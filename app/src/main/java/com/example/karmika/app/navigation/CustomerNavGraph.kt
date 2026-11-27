package com.example.karmika.app.navigation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.karmika.app.navigation.KarmikaRoute
import com.example.karmika.feature.customer.booking.BookingFormScreen
import com.example.karmika.feature.customer.booking.CustomerBookingScreen
import com.example.karmika.feature.customer.booking_confirmation.BookingConfirmationScreen
import com.example.karmika.feature.customer.home.CustomerHomeScreen
import com.example.karmika.feature.customer.notification.CustomerNotificationScreen
import com.example.karmika.feature.customer.notification.NotificationPreferencesScreen
import com.example.karmika.feature.customer.profile.AccountSecurityScreen
import com.example.karmika.feature.customer.profile.AccountSettingsScreen
import com.example.karmika.feature.customer.profile.AppPreferencesScreen
import com.example.karmika.feature.customer.profile.CustomerProfileScreen
import com.example.karmika.feature.customer.profile.SavedCompaniesScreen
import com.example.karmika.feature.customer.profile.PrivacyPolicyScreen
import com.example.karmika.feature.customer.profile.TermsConditionsScreen
import com.example.karmika.feature.customer.payments.CustomerPaymentsScreen
import com.example.karmika.feature.customer.search.CustomerSearchScreen
import com.example.karmika.feature.customer.service_details.ServiceDetailsScreen
import com.example.karmika.feature.customer.services.ServiceCompaniesScreen
import com.example.karmika.feature.customer.services.ServicesScreen
import com.example.karmika.feature.customer.support.CustomerHelpSupportScreen
import com.example.karmika.feature.customer.navigation.CustomerTopBar
import com.example.karmika.feature.customer.navigation.CustomerBottomBar

@Composable
fun CustomerNavGraph(
    onLogout: () -> Unit = {}
) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isFullScreenRoute = currentRoute in setOf(
        KarmikaRoute.CustomerSearch.route,
        KarmikaRoute.CustomerNotifications.route,
        KarmikaRoute.NotificationPreferences.route,
        KarmikaRoute.AccountSettings.route,
        KarmikaRoute.AppPreferences.route,
        KarmikaRoute.CustomerHelpSupport.route,
        KarmikaRoute.ServiceCompanies.route,
        KarmikaRoute.CustomerServiceDetails.route,
        KarmikaRoute.CustomerBookingForm.route,
        KarmikaRoute.CustomerBookingConfirmation.route,
        KarmikaRoute.SavedCompanies.route,
        KarmikaRoute.CustomerPayments.route
    )

    val pagerState = rememberPagerState(initialPage = 0) { 3 }
    val coroutineScope = rememberCoroutineScope()

    val activeTabRoute = when (pagerState.currentPage) {
        0 -> KarmikaRoute.CustomerHome.route
        1 -> KarmikaRoute.CustomerBooking.route
        2 -> KarmikaRoute.CustomerProfile.route
        else -> currentRoute
    }

    val isBarsVisible = remember { mutableStateOf(true) }

    LaunchedEffect(currentRoute) {
        isBarsVisible.value = true
        when (currentRoute) {
            KarmikaRoute.CustomerHome.route -> pagerState.scrollToPage(0)
            KarmikaRoute.CustomerBooking.route -> pagerState.scrollToPage(1)
            KarmikaRoute.CustomerProfile.route -> pagerState.scrollToPage(2)
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        val targetRoute = when (pagerState.currentPage) {
            0 -> KarmikaRoute.CustomerHome.route
            1 -> KarmikaRoute.CustomerBooking.route
            2 -> KarmikaRoute.CustomerProfile.route
            else -> null
        }
        if (targetRoute != null && currentRoute in setOf(
                KarmikaRoute.CustomerHome.route,
                KarmikaRoute.CustomerBooking.route,
                KarmikaRoute.CustomerProfile.route
            ) && currentRoute != targetRoute) {
            navigateToMainTab(navController, targetRoute)
        }
    }

    Scaffold(
        topBar = {
            if (!isFullScreenRoute) {
                CustomerTopBar(
                    onNotificationClick = {
                        navController.navigate(
                            KarmikaRoute.CustomerNotifications.route
                        )
                    }
                )
            }
        },

        bottomBar = {
            if (!isFullScreenRoute) {
                CustomerBottomBar(
                    currentRoute = activeTabRoute,

                    onHomeClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(0)
                        }
                        navigateToMainTab(navController, KarmikaRoute.CustomerHome.route)
                    },

                    onBookingClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(1)
                        }
                        navigateToMainTab(navController, KarmikaRoute.CustomerBooking.route)
                    },

                    onProfileClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(2)
                        }
                        navigateToMainTab(navController, KarmikaRoute.CustomerProfile.route)
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = KarmikaRoute.CustomerHome.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                val initialOrder = getTabOrder(initialState.destination.route)
                val targetOrder = getTabOrder(targetState.destination.route)

                if (initialOrder != -1 && targetOrder != -1) {
                    if (targetOrder > initialOrder) {
                        slideInHorizontally(
                            initialOffsetX = { fullWidth -> fullWidth },
                            animationSpec = tween(300, easing = FastOutSlowInEasing)
                        ) + fadeIn(animationSpec = tween(300))
                    } else {
                        slideInHorizontally(
                            initialOffsetX = { fullWidth -> -fullWidth },
                            animationSpec = tween(300, easing = FastOutSlowInEasing)
                        ) + fadeIn(animationSpec = tween(300))
                    }
                } else {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeIn(animationSpec = tween(300))
                }
            },
            exitTransition = {
                val initialOrder = getTabOrder(initialState.destination.route)
                val targetOrder = getTabOrder(targetState.destination.route)

                if (initialOrder != -1 && targetOrder != -1) {
                    if (targetOrder > initialOrder) {
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> -fullWidth },
                            animationSpec = tween(300, easing = FastOutSlowInEasing)
                        ) + fadeOut(animationSpec = tween(300))
                    } else {
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> fullWidth },
                            animationSpec = tween(300, easing = FastOutSlowInEasing)
                        ) + fadeOut(animationSpec = tween(300))
                    }
                } else {
                    slideOutHorizontally(
                        targetOffsetX = { fullWidth -> -fullWidth },
                        animationSpec = tween(300, easing = FastOutSlowInEasing)
                    ) + fadeOut(animationSpec = tween(300))
                }
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> -fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(300))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(300, easing = FastOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(300))
            }
        ) {

            // ==================================================
            // HOME / MAIN TABS PAGER
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerHome.route
            ) {
                CustomerMainTabPager(
                    pagerState = pagerState,
                    navController = navController,
                    onLogout = onLogout
                )
            }

            // ==================================================
            // SEARCH
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerSearch.route
            ) {
                CustomerSearchScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // SERVICES LIST
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerServices.route,
                arguments = listOf(
                    navArgument("categoryId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->

                val categoryId =
                    backStackEntry.arguments
                        ?.getString("categoryId")
                        ?: "all"

                ServicesScreen(
                    categoryId = categoryId,

                    onServiceClick = { service ->
                        navController.navigate(
                            KarmikaRoute.ServiceCompanies.createRoute(
                                service.id
                            )
                        )
                    },

                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // SERVICE COMPANIES (PROVIDERS LIST)
            // ==================================================

            composable(
                route = KarmikaRoute.ServiceCompanies.route,
                arguments = listOf(
                    navArgument("serviceId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val serviceId = backStackEntry.arguments?.getString("serviceId") ?: return@composable

                ServiceCompaniesScreen(
                    serviceId = serviceId,
                    onCompanyClick = { companyId ->
                        navController.navigate(
                            KarmikaRoute.CustomerServiceDetails.createRoute(
                                serviceId
                            )
                        )
                    },
                    onBookNowClick = { sId, compName ->
                        navController.navigate(
                            KarmikaRoute.CustomerBookingForm.createRoute(
                                sId,
                                compName
                            )
                        )
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // SERVICE DETAILS
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerServiceDetails.route,
                arguments = listOf(
                    navArgument("serviceId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->

                val serviceId =
                    backStackEntry.arguments
                        ?.getString("serviceId")
                        ?: return@composable

                ServiceDetailsScreen(
                    serviceId = serviceId,

                    onBackClick = {
                        navController.popBackStack()
                    },

                    onCloseClick = {
                        navController.popBackStack(
                            KarmikaRoute.CustomerHome.route,
                            inclusive = false
                        )
                    },

                    onBookNowClick = {
                        val companyName = getCompanyNameForService(serviceId)
                        val serviceName = getServiceNameForService(serviceId)
                        navController.navigate(
                            KarmikaRoute.CustomerBookingForm.createRoute(
                                serviceId,
                                companyName,
                                serviceName
                            )
                        )
                    }
                )
            }

            // ==================================================
            // BOOKING FORM
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerBookingForm.route,
                arguments = listOf(
                    navArgument("serviceId") {
                        type = NavType.StringType
                    },
                    navArgument("companyName") {
                        type = NavType.StringType
                        defaultValue = "Apex Cooperative Services Ltd"
                        nullable = true
                    },
                    navArgument("serviceName") {
                        type = NavType.StringType
                        defaultValue = "Residential Electrical Repair & Wiring"
                        nullable = true
                    }
                )
            ) { backStackEntry ->

                val serviceId =
                    backStackEntry.arguments
                        ?.getString("serviceId")
                        ?: return@composable

                val rawCompanyName =
                    backStackEntry.arguments
                        ?.getString("companyName")
                        ?: "Apex Cooperative Services Ltd"
                val companyName = java.net.URLDecoder.decode(rawCompanyName, "UTF-8")

                val rawServiceName =
                    backStackEntry.arguments
                        ?.getString("serviceName")
                        ?: "Residential Electrical Repair & Wiring"
                val serviceName = java.net.URLDecoder.decode(rawServiceName, "UTF-8")

                BookingFormScreen(
                    serviceId = serviceId,
                    passedCompanyName = companyName,
                    passedServiceName = serviceName,

                    onBackClick = {
                        navController.popBackStack()
                    },

                    onBookingConfirmed = { confirmedCompany, confirmedService, confirmedDate, confirmedTime, amount ->
                        val encodedCompany = java.net.URLEncoder.encode(confirmedCompany, "UTF-8")
                        val encodedService = java.net.URLEncoder.encode(confirmedService, "UTF-8")
                        val encodedDate = java.net.URLEncoder.encode(confirmedDate, "UTF-8")
                        val encodedTime = java.net.URLEncoder.encode(confirmedTime, "UTF-8")
                        navController.navigate(
                            KarmikaRoute.CustomerBookingConfirmation.route + "?companyName=$encodedCompany&serviceName=$encodedService&bookingDate=$encodedDate&bookingTime=$encodedTime&amount=$amount"
                        ) {
                            popUpTo(
                                KarmikaRoute.CustomerBookingForm.route
                            ) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // ==================================================
            // BOOKING CONFIRMATION
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerBookingConfirmation.route + "?companyName={companyName}&serviceName={serviceName}&bookingDate={bookingDate}&bookingTime={bookingTime}&amount={amount}",
                arguments = listOf(
                    navArgument("companyName") { type = NavType.StringType; defaultValue = "Apex Cooperative Services Ltd"; nullable = true },
                    navArgument("serviceName") { type = NavType.StringType; defaultValue = "Residential Electrical Repair & Wiring"; nullable = true },
                    navArgument("bookingDate") { type = NavType.StringType; defaultValue = "21 Nov 2026"; nullable = true },
                    navArgument("bookingTime") { type = NavType.StringType; defaultValue = "10:00 AM"; nullable = true },
                    navArgument("amount") { type = NavType.IntType; defaultValue = 499 }
                )
            ) { backStackEntry ->
                val rawCompanyName = backStackEntry.arguments?.getString("companyName") ?: "Apex Cooperative Services Ltd"
                val companyName = java.net.URLDecoder.decode(rawCompanyName, "UTF-8")

                val rawServiceName = backStackEntry.arguments?.getString("serviceName") ?: "Residential Electrical Repair & Wiring"
                val serviceName = java.net.URLDecoder.decode(rawServiceName, "UTF-8")

                val rawBookingDate = backStackEntry.arguments?.getString("bookingDate") ?: "21 Nov 2026"
                val bookingDate = java.net.URLDecoder.decode(rawBookingDate, "UTF-8")

                val rawBookingTime = backStackEntry.arguments?.getString("bookingTime") ?: "10:00 AM"
                val bookingTime = java.net.URLDecoder.decode(rawBookingTime, "UTF-8")

                val amount = backStackEntry.arguments?.getInt("amount") ?: 499

                BookingConfirmationScreen(
                    bookingId = "REQ-1001",
                    serviceName = serviceName,
                    companyName = companyName,
                    bookingDate = bookingDate,
                    bookingTime = bookingTime,
                    totalAmount = amount,
                    status = "PENDING",

                    onViewBookingsClick = {
                        navigateToMainTab(
                            navController = navController,
                            route = KarmikaRoute.CustomerBooking.route
                        )
                    },

                    onViewPaymentsClick = {
                        navController.navigate(KarmikaRoute.CustomerPayments.route) {
                            popUpTo(KarmikaRoute.CustomerBookingConfirmation.route) {
                                inclusive = true
                            }
                        }
                    },

                    onBackToHomeClick = {
                        navController.popBackStack(
                            KarmikaRoute.CustomerHome.route,
                            inclusive = false
                        )
                    }
                )
            }

            // ==================================================
            // BOOKINGS
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerBooking.route
            ) {
                CustomerMainTabPager(
                    pagerState = pagerState,
                    navController = navController,
                    onLogout = onLogout
                )
            }

            // ==================================================
            // PROFILE
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerProfile.route
            ) {
                CustomerMainTabPager(
                    pagerState = pagerState,
                    navController = navController,
                    onLogout = onLogout
                )
            }

            // ==================================================
            // ACCOUNT SETTINGS
            // ==================================================

            composable(
                route = KarmikaRoute.AccountSettings.route
            ) {
                AccountSettingsScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // APP PREFERENCES
            // ==================================================

            composable(
                route = KarmikaRoute.AppPreferences.route
            ) {
                AppPreferencesScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // NOTIFICATION PREFERENCES
            // ==================================================

            composable(
                route = KarmikaRoute.NotificationPreferences.route
            ) {
                NotificationPreferencesScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // HELP & SUPPORT
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerHelpSupport.route
            ) {
                CustomerHelpSupportScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // NOTIFICATIONS (HISTORY / INBOX)
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerNotifications.route
            ) {
                CustomerNotificationScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // SAVED COMPANIES
            // ==================================================

            composable(
                route = KarmikaRoute.SavedCompanies.route
            ) {
                SavedCompaniesScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onCompanyClick = { companyId ->
                        navController.navigate(
                            KarmikaRoute.CustomerServiceDetails.createRoute("service_1")
                        )
                    },
                    onBookNowClick = { companyId ->
                        navController.navigate(
                            KarmikaRoute.CustomerBookingForm.createRoute("service_1")
                        )
                    },
                    onExploreClick = {
                        navController.navigate(
                            KarmikaRoute.CustomerServices.createRoute("all")
                        )
                    }
                )
            }

            // ==================================================
            // CUSTOMER PAYMENTS & INVOICES
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerPayments.route
            ) {
                CustomerPaymentsScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // CUSTOMER PRIVACY POLICY
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerPrivacyPolicy.route
            ) {
                PrivacyPolicyScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // CUSTOMER TERMS & CONDITIONS
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerTermsConditions.route
            ) {
                TermsConditionsScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // ==================================================
            // CUSTOMER ACCOUNT SECURITY
            // ==================================================

            composable(
                route = KarmikaRoute.CustomerAccountSecurity.route
            ) {
                AccountSecurityScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

private fun getTabOrder(route: String?): Int {
    return when (route) {
        KarmikaRoute.CustomerHome.route -> 0
        KarmikaRoute.CustomerBooking.route -> 1
        KarmikaRoute.CustomerProfile.route -> 2
        else -> -1
    }
}

@Composable
private fun CustomerMainTabPager(
    pagerState: androidx.compose.foundation.pager.PagerState,
    navController: NavHostController,
    onLogout: () -> Unit
) {
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        when (page) {
            0 -> CustomerHomeScreen(
                onSearchClick = {
                    navController.navigate(KarmikaRoute.CustomerSearch.route)
                },
                onServiceClick = { categoryId ->
                    if (categoryId == "all") {
                        navController.navigate(KarmikaRoute.CustomerServices.createRoute("all"))
                    } else {
                        val serviceId = when (categoryId) {
                            "plumbing" -> "service_1"
                            "electrician" -> "service_2"
                            "cleaning" -> "service_3"
                            "ac_repair" -> "service_4"
                            "painting" -> "service_5"
                            "carpentry" -> "service_6"
                            else -> "service_1"
                        }
                        navController.navigate(KarmikaRoute.ServiceCompanies.createRoute(serviceId))
                    }
                },
                onPopularServiceClick = { serviceId ->
                    navController.navigate(KarmikaRoute.CustomerServiceDetails.createRoute(serviceId))
                },
                onCompanyViewClick = { company ->
                    navController.navigate(KarmikaRoute.CustomerServiceDetails.createRoute(company.serviceId))
                },
                onCompanyBookClick = { company ->
                    navController.navigate(
                        KarmikaRoute.CustomerBookingForm.createRoute(
                            serviceId = company.serviceId,
                            companyName = company.name,
                            serviceName = company.serviceName
                        )
                    )
                }
            )
            1 -> CustomerBookingScreen()
            2 -> CustomerProfileScreen(
                onLogout = onLogout,
                onPaymentClick = {
                    navController.navigate(KarmikaRoute.CustomerPayments.route)
                },
                onFavoriteCompaniesClick = {
                    navController.navigate(KarmikaRoute.SavedCompanies.route)
                },
                onAccountSettingsClick = {
                    navController.navigate(KarmikaRoute.AccountSettings.route)
                },
                onSettingsClick = {
                    navController.navigate(KarmikaRoute.AppPreferences.route)
                },
                onNotificationsClick = {
                    navController.navigate(KarmikaRoute.NotificationPreferences.route)
                },
                onHelpSupportClick = {
                    navController.navigate(KarmikaRoute.CustomerHelpSupport.route)
                },
                onPrivacyPolicyClick = {
                    navController.navigate(KarmikaRoute.CustomerPrivacyPolicy.route)
                },
                onTermsConditionsClick = {
                    navController.navigate(KarmikaRoute.CustomerTermsConditions.route)
                },
                onSecurityClick = {
                    navController.navigate(KarmikaRoute.CustomerAccountSecurity.route)
                }
            )
        }
    }
}

private fun navigateToMainTab(
    navController: NavHostController,
    route: String
) {
    navController.navigate(route) {

        popUpTo(
            KarmikaRoute.CustomerHome.route
        ) {
            saveState = true
        }

        launchSingleTop = true
        restoreState = true
    }
}

private fun getCompanyNameForService(serviceId: String): String {
    return when (serviceId) {
        "service_1" -> "Karmika Home Services"
        "service_2" -> "QuickFix Solutions"
        "service_3" -> "Apex Cooperative Services Ltd"
        "service_4" -> "CoolCare Services"
        "service_5" -> "ColorCraft Services"
        "service_6" -> "WoodWorks Experts"
        else -> "Apex Cooperative Services Ltd"
    }
}

private fun getServiceNameForService(serviceId: String): String {
    return when (serviceId) {
        "service_1" -> "Home Cleaning Service"
        "service_2" -> "Plumbing & Leak Repair"
        "service_3" -> "Residential Electrical Repair & Wiring"
        "service_4" -> "AC Repair & Maintenance"
        "service_5" -> "Interior Painting Service"
        "service_6" -> "Carpentry & Furniture Repair"
        else -> "Residential Electrical Repair & Wiring"
    }
}
