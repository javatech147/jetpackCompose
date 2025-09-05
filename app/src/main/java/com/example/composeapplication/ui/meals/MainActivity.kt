package com.example.composeapplication.ui.meals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composeapplication.ui.theme.ComposeApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeApplicationTheme {
                HelloWorld()
            }
        }
    }
}

@Composable
fun HelloWorld() {
    val mealsCategoriesViewModel = viewModel<MealsCategoriesViewModel>()
    Text(text = "Hello World!")
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    ComposeApplicationTheme {
        HelloWorld()
    }
}
