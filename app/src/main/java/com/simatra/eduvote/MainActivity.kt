package com.simatra.eduvote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.simatra.eduvote.navigation.EduVoteNavGraph
import com.simatra.eduvote.ui.theme.EduVoteTheme
import com.simatra.eduvote.ui.theme.Navy
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // Edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            EduVoteTheme {
                // Transparent status/nav bars with dark icons=false (light icons on dark bg)
                val sysUi = rememberSystemUiController()
                sysUi.setSystemBarsColor(color = Navy, darkIcons = false)

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Navy
                ) {
                    val navController = rememberNavController()
                    EduVoteNavGraph(navController = navController)
                }
            }
        }
    }
}
