package de.company.composenav3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import de.company.composenav3.composables.MainNavigation
import de.company.composenav3.ui.theme.ComposeNav3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeNav3Theme {
                MainNavigation()
            }
        }
    }
}