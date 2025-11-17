package com.zatswahm.quotify.ui.screens.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.zatswahm.quotify.R
import com.zatswahm.quotify.model.ThemeMode
import com.zatswahm.quotify.ui.theme.QuotifyTheme
import kotlinx.coroutines.delay

@Composable
fun SplashRoute(
    onFinished: (Boolean) -> Unit,
    viewModel: SplashViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    SplashScreen()

    if (state.isReady) {
        LaunchedEffect(state.showOnboarding) {
            delay(500)
            onFinished(state.showOnboarding)
        }
    }
}

@Composable
private fun SplashScreen(modifier: Modifier = Modifier) {
    val animation = remember { Animatable(0.8f) }
    LaunchedEffect(Unit) {
        animation.animateTo(1.1f, animationSpec = tween(1200))
    }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        AnimatedVisibility(visible = true) {
            Box(contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        modifier = Modifier
                            .size(160.dp)
                            .scale(animation.value),
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = stringResource(id = R.string.app_name),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun SplashPreview() {
    QuotifyTheme(themeMode = ThemeMode.SYSTEM) {
        SplashScreen()
    }
}

