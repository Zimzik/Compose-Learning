package com.example.composelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.composelearning.AppRoute.Tab.Items
import com.example.composelearning.AppRoute.Tab.Profile
import com.example.composelearning.AppRoute.Tab.Settings
import com.example.composelearning.ui.theme.ComposeLearningTheme

val rootTabs = listOf(Items, Settings, Profile)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeLearningTheme {
                AppScaffold()
            }
        }
    }
}