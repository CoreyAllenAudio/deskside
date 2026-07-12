package com.coreyallen.deskside

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.coreyallen.deskside.navigation.AppNav
import com.coreyallen.deskside.ui.theme.DeskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DeskTheme {
                Surface {
                    AppNav()
                }
            }
        }
    }
}