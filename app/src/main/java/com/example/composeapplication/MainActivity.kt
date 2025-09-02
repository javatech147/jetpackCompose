package com.example.composeapplication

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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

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
    val mutableStateListOfNames =
        remember { mutableStateListOf<String>("Sachin", "Sehwag", "Dhoni") }
    val newNameStateContent = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GreetingList(
            mutableStateListOfNames = mutableStateListOfNames,
            onAddNameClick = { mutableStateListOfNames.add(newNameStateContent.value) },
            newNameStateValue = newNameStateContent.value,
            onTextFieldValueChange = { newValue ->
                newNameStateContent.value = newValue
            }
        )
    }
}

@Composable
fun GreetingList(
    mutableStateListOfNames: List<String>,
    onAddNameClick: () -> Unit,
    newNameStateValue: String,
    onTextFieldValueChange: (newValue: String) -> Unit
) {
    for (name in mutableStateListOfNames) {
        Greeting(name = name)
    }
    TextField(value = newNameStateValue, onValueChange = onTextFieldValueChange)

    Button(onClick = onAddNameClick) {
        Text("Add Player")
    }
}

@Composable
fun Greeting(name: String) {
    Text(
        text = "Hello $name!",
        style = TextStyle(fontSize = 36.sp)
    )
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    MainScreen()
}
