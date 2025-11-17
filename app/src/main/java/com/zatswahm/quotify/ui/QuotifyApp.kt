package com.zatswahm.quotify.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.zatswahm.quotify.AppContainer
import com.zatswahm.quotify.AppViewModelFactory
import com.zatswahm.quotify.model.ThemeMode
import com.zatswahm.quotify.ui.screens.home.HomeRoute
import com.zatswahm.quotify.ui.screens.onboarding.OnboardingRoute
import com.zatswahm.quotify.ui.screens.onboarding.OnboardingViewModel
import com.zatswahm.quotify.ui.screens.splash.SplashRoute
import com.zatswahm.quotify.ui.screens.splash.SplashViewModel
import com.zatswahm.quotify.ui.theme.QuotifyTheme
import kotlinx.coroutines.launch

private const val SplashRouteName = "splash"
private const val OnboardingRouteName = "onboarding"
private const val HomeRouteName = "home"

@Composable
fun QuotifyApp(appContainer: AppContainer) {
    val navController = rememberNavController()
    val repository = appContainer.repository
    val viewModelFactory = remember { AppViewModelFactory(repository) }
    val themeMode by repository.themeModeFlow().collectAsState(initial = ThemeMode.SYSTEM)
    val coroutineScope = rememberCoroutineScope()

    QuotifyTheme(themeMode = themeMode) {
        NavHost(
            navController = navController,
            startDestination = SplashRouteName
        ) {
            composable(SplashRouteName) {
                val splashViewModel: SplashViewModel = viewModel(factory = viewModelFactory)
                SplashRoute(
                    viewModel = splashViewModel,
                    onFinished = { showOnboarding ->
                        if (showOnboarding) {
                            navController.navigate(OnboardingRouteName) {
                                popUpTo(SplashRouteName) { inclusive = true }
                            }
                        } else {
                            navController.navigate(HomeRouteName) {
                                popUpTo(SplashRouteName) { inclusive = true }
                            }
                        }
                    }
                )
            }
            composable(OnboardingRouteName) {
                val onboardingViewModel: OnboardingViewModel = viewModel(factory = viewModelFactory)
                OnboardingRoute(
                    viewModel = onboardingViewModel,
                    onFinished = {
                        navController.navigate(HomeRouteName) {
                            popUpTo(OnboardingRouteName) { inclusive = true }
                        }
                    }
                )
            }
            composable(HomeRouteName) {
                HomeRoute(
                    factory = viewModelFactory,
                    themeMode = themeMode,
                    onThemeModeChange = { mode ->
                        coroutineScope.launch {
                            repository.setThemeMode(mode)
                        }
                    }
                )
            }
        }
    }
}

