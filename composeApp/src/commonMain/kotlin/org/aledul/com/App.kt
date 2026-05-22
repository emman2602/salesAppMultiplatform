package org.aledul.com

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.aledul.com.shared.di.sharedModule
import org.aledul.com.shared.presentation.AppNavigation
import org.koin.compose.KoinApplication

@Composable
fun App() {
    KoinApplication(
        application = {
            modules(sharedModule)
        }
    ) {
        MaterialTheme {
            AppNavigation()
        }
    }
}