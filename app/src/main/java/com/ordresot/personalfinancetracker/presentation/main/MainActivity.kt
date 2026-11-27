package com.ordresot.personalfinancetracker.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ordresot.personalfinancetracker.ui.theme.PersonalFinanceTrackerTheme
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val viewModel: MainActivityViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PersonalFinanceTrackerTheme {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    PersonalFinanceTrackerTheme {

    }
}
