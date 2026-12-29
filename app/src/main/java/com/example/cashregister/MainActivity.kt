package com.example.cashregister

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cashregister.data.UserPreferencesRepository
import com.example.cashregister.ui.CashRegisterViewModel
import com.example.cashregister.ui.screens.AppearanceScreen
import com.example.cashregister.ui.screens.CalculatorScreen
import com.example.cashregister.ui.screens.HistoryScreen
import com.example.cashregister.ui.theme.CashRegisterTheme
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: CashRegisterViewModel = viewModel()
            val repository = rememberRepository()
            val themeMode by repository.themeMode.collectAsState(initial = "system")
            val dynamicColor by repository.dynamicColor.collectAsState(initial = true)
            val seedColor by repository.seedColor.collectAsState(initial = 0xFF00695C.toInt())
            val density by repository.density.collectAsState(initial = "standard")
            val cornerStyle by repository.cornerStyle.collectAsState(initial = "soft")
            val showBadges by repository.showBadges.collectAsState(initial = true)

            CashRegisterTheme(
                themeMode = themeMode,
                dynamicColor = dynamicColor,
                seedColor = seedColor,
                cornerStyle = cornerStyle
            ) {
                val navController = rememberNavController()
                Surface(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "calculator") {
                        composable("calculator") {
                            CalculatorScreen(
                                viewModel = viewModel,
                                onNavigateToAppearance = { navController.navigate("appearance") },
                                onNavigateToHistory = { navController.navigate("history") }
                            )
                        }
                        composable("appearance") {
                            AppearanceScreen(
                                themeMode = themeMode,
                                dynamicColor = dynamicColor,
                                seedColor = seedColor,
                                density = density,
                                cornerStyle = cornerStyle,
                                showBadges = showBadges,
                                onThemeModeChange = { runBlocking { repository.saveThemeMode(it) } },
                                onDynamicColorChange = { runBlocking { repository.saveDynamicColor(it) } },
                                onSeedColorChange = { runBlocking { repository.saveSeedColor(it) } },
                                onDensityChange = { runBlocking { repository.saveDensity(it) } },
                                onCornerStyleChange = { runBlocking { repository.saveCornerStyle(it) } },
                                onShowBadgesChange = { runBlocking { repository.saveShowBadges(it) } },
                                onReset = { runBlocking { repository.resetAppearance() } }
                            )
                        }
                        composable("history") {
                            val history by viewModel.history.collectAsState()
                            HistoryScreen(history = history, onClear = { viewModel.clearHistory() })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun rememberRepository(): UserPreferencesRepository {
    val context = LocalContext.current
    return remember { UserPreferencesRepository(context) }
}