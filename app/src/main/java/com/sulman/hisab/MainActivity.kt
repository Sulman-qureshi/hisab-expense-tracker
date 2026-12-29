package com.sulman.hisab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sulman.hisab.ui.HomeViewModel
import com.sulman.hisab.ui.screens.HomeScreen
import com.sulman.hisab.ui.theme.HisabTheme
import com.sulman.hisab.ui.theme.ScreenMint

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = (application as HisabApp).entryRepository

        setContent {
            HisabTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = ScreenMint) {
                    val homeViewModel: HomeViewModel = viewModel(
                        factory = HomeViewModel.factory(repository)
                    )
                    HomeScreen(homeViewModel)
                }
            }
        }
    }
}
