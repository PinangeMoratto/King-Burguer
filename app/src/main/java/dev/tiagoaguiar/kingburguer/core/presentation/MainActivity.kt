package dev.tiagoaguiar.kingburguer.core.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dagger.hilt.android.AndroidEntryPoint
import dev.tiagoaguiar.kingburguer.compose.theme.KingBurguerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                Log.d("MainActivity", "keep on!!")
                viewModel.hasSession.value == null
            }
        }

        setContent {
            KingBurguerTheme(dynamicColor = false) {
                val startState = viewModel.hasSession.collectAsState()
                Log.d("MainActivity", "compose started! $startState")
                startState.value?.let { logged ->
                    val startDestination = if (logged) Screen.MAIN else Screen.LOGIN
                    KingBurguerApp(startDestination)
                }
            }
        }

    }
}