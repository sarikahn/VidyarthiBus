package com.vidyarthibus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.vidyarthibus.ui.navigation.VidyarthiBusNavHost
import com.vidyarthibus.ui.theme.VidyarthiBusTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VidyarthiBusTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    VidyarthiBusNavHost()
                }
            }
        }
    }
}
