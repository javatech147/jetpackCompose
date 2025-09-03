package com.example.composeapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    val newNameStateContent = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GreetingList(
            newNameStateValue = newNameStateContent.value,
            onTextFieldValueChange = { newValue ->
                newNameStateContent.value = newValue
            }
        )
    }
}

@Composable
fun GreetingList(
    newNameStateValue: String,
    onTextFieldValueChange: (newValue: String) -> Unit
) {
    TextField(value = newNameStateValue, onValueChange = onTextFieldValueChange)

    Button(onClick = { }) {
        Text(newNameStateValue)
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    MainScreen()
}
