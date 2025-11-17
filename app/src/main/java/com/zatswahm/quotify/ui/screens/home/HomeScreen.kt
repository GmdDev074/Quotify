package com.zatswahm.quotify.ui.screens.home

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.NoteAlt
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.StarRate
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zatswahm.quotify.AppViewModelFactory
import com.zatswahm.quotify.R
import com.zatswahm.quotify.model.ThemeMode
import com.zatswahm.quotify.ui.screens.quotes.QuotesRoute
import com.zatswahm.quotify.ui.screens.quotes.QuotesViewModel
import com.zatswahm.quotify.ui.screens.saved.SavedQuotesRoute
import com.zatswahm.quotify.ui.screens.saved.SavedQuotesViewModel
import com.zatswahm.quotify.ui.screens.selfnotes.SelfNotesRoute
import com.zatswahm.quotify.ui.screens.selfnotes.SelfNotesViewModel
import kotlinx.coroutines.launch

@Composable
fun HomeRoute(
    factory: AppViewModelFactory,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    val quotesViewModel: QuotesViewModel = viewModel(factory = factory)
    val notesViewModel: SelfNotesViewModel = viewModel(factory = factory)
    val savedQuotesViewModel: SavedQuotesViewModel = viewModel(factory = factory)
    HomeScreen(
        quotesViewModel = quotesViewModel,
        notesViewModel = notesViewModel,
        savedQuotesViewModel = savedQuotesViewModel,
        themeMode = themeMode,
        onThemeModeChange = onThemeModeChange
    )
}

sealed class HomeTab(val label: String, val icon: ImageVector) {
    data object Quotes : HomeTab("Quotes", Icons.Outlined.FormatQuote)
    data object Notes : HomeTab("Self Notes", Icons.Outlined.NoteAlt)
    data object Saved : HomeTab("Saved", Icons.Outlined.FavoriteBorder)
}

private val homeTabs = listOf(HomeTab.Quotes, HomeTab.Notes, HomeTab.Saved)

data class DrawerAction(
    val label: String,
    val icon: ImageVector,
    val action: () -> Unit
)

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    quotesViewModel: QuotesViewModel,
    notesViewModel: SelfNotesViewModel,
    savedQuotesViewModel: SavedQuotesViewModel,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    val context = LocalContext.current
    val drawerActions = remember(context) { defaultDrawerActions(context) }
    var selectedTab by remember { mutableStateOf<HomeTab>(HomeTab.Quotes) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerTonalElevation = 6.dp,
                drawerContainerColor = MaterialTheme.colorScheme.surface
            ) {
                DrawerContent(
                    actions = drawerActions,
                    themeMode = themeMode,
                    onThemeModeChange = { mode ->
                        onThemeModeChange(mode)
                        scope.launch { drawerState.close() }
                    },
                    onActionClick = { action ->
                        action.action()
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = stringResource(id = R.string.app_name)) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(imageVector = Icons.Outlined.Menu, contentDescription = "Menu")
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    homeTabs.forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { padding ->
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                label = "Home tabs"
            ) { tab ->
                when (tab) {
                    HomeTab.Quotes -> QuotesRoute(viewModel = quotesViewModel)
                    HomeTab.Notes -> SelfNotesRoute(viewModel = notesViewModel)
                    HomeTab.Saved -> SavedQuotesRoute(viewModel = savedQuotesViewModel)
                }
            }
        }
    }
}

@Composable
private fun DrawerContent(
    actions: List<DrawerAction>,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    onActionClick: (DrawerAction) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier.height(80.dp)
                )
                Text(
                    text = stringResource(id = R.string.app_name),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Appearance",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ThemeChooser(
            themeMode = themeMode,
            onThemeModeChange = onThemeModeChange
        )
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))
        actions.forEach { action ->
            NavigationDrawerItem(
                label = { Text(action.label) },
                selected = false,
                onClick = { onActionClick(action) },
                icon = { Icon(action.icon, contentDescription = action.label) }
            )
        }
    }
}

private data class ThemeOption(
    val mode: ThemeMode,
    val label: String,
    val icon: ImageVector
)

private val themeOptions = listOf(
    ThemeOption(ThemeMode.SYSTEM, "System", Icons.Outlined.Tune),
    ThemeOption(ThemeMode.LIGHT, "Light", Icons.Outlined.LightMode),
    ThemeOption(ThemeMode.DARK, "Dark", Icons.Outlined.DarkMode)
)

@Composable
private fun ThemeChooser(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        themeOptions.forEach { option ->
            FilterChip(
                selected = themeMode == option.mode,
                onClick = { onThemeModeChange(option.mode) },
                label = { Text(option.label) },
                leadingIcon = { Icon(option.icon, contentDescription = option.label) }
            )
        }
    }
}

fun defaultDrawerActions(context: Context): List<DrawerAction> = listOf(
    DrawerAction(
        label = "Rate us",
        icon = Icons.Outlined.StarRate,
        action = { openPlayStore(context) }
    ),
    DrawerAction(
        label = "Share app",
        icon = Icons.Outlined.Share,
        action = { shareApp(context) }
    ),
    DrawerAction(
        label = "Privacy policy",
        icon = Icons.Outlined.PrivacyTip,
        action = { openUrl(context, "https://example.com/privacy") }
    ),
    DrawerAction(
        label = "Contact us",
        icon = Icons.Outlined.Email,
        action = { openEmail(context, "hello@quotify.app") }
    ),
    DrawerAction(
        label = "Terms & conditions",
        icon = Icons.Outlined.Gavel,
        action = { openUrl(context, "https://example.com/terms") }
    )
)

private fun openPlayStore(context: Context) {
    val packageName = context.packageName
    val marketIntent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$packageName"))
    val webIntent =
        Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$packageName"))
    try {
        context.startActivity(marketIntent)
    } catch (e: ActivityNotFoundException) {
        context.startActivity(webIntent)
    }
}

private fun shareApp(context: Context) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Quotify")
        putExtra(
            Intent.EXTRA_TEXT,
            "Explore uplifting quotes with Quotify: https://play.google.com/store/apps/details?id=${context.packageName}"
        )
    }
    context.startActivity(Intent.createChooser(intent, "Share Quotify"))
}

private fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
}

private fun openEmail(context: Context, email: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:")
        putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
        putExtra(Intent.EXTRA_SUBJECT, "Quotify Support")
    }
    context.startActivity(Intent.createChooser(intent, "Contact Quotify"))
}

