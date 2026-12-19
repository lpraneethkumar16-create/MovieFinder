package com.praneeth.moviefinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.praneeth.moviefinder.ui.search.SearchViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-activity app: Compose screens (Layer 5) will live inside this one Activity.
 *
 * @AndroidEntryPoint lets Hilt inject into this Activity (and into ViewModels it creates
 * with hiltViewModel()). Without it, Hilt cannot reach an Android class, because the
 * system creates Activities, not us.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold { innerPadding ->
                    Box(
                        modifier = Modifier.fillMaxSize().padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        // Temporary (Layer 4 check): replaced by SearchScreen in Layer 5.
                        val vm: SearchViewModel = hiltViewModel()
                        val state by vm.uiState.collectAsStateWithLifecycle()
                        Text("loading=${state.isLoading}  movies=${state.movies.size}  error=${state.error}")
                    }
                }
            }
        }
    }
}
