package com.example.composeapplication.ui.meals

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.imageLoader
import coil3.util.DebugLogger
import com.example.composeapplication.R
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.ui.theme.ComposeApplicationTheme

@Composable
fun MealDetailsScreen(categoryId: String?) {
    val mealDetailViewModel: MealDetailsViewModel = viewModel()
    mealDetailViewModel.getMealCategoryById(categoryId = categoryId.orEmpty())
    val category: Category? = mealDetailViewModel.mealCategoryState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val imageLoader = LocalContext.current.imageLoader.newBuilder()
            .logger(DebugLogger())
            .build()
        AsyncImage(
            model = category?.imageUrl,
            contentDescription = "Profile Picture",
            placeholder = painterResource(R.drawable.ic_launcher_background),
            fallback = painterResource(R.drawable.ic_launcher_background),
            modifier = Modifier
                .size(size = 288.dp)
                .padding(4.dp)
                .clip(shape = CircleShape)
                .align(alignment = Alignment.CenterHorizontally),
            imageLoader = imageLoader
        )
        Button(onClick = {}, modifier = Modifier.padding(16.dp)) {
            Text("Change state of meal image")
        }
        Text(
            text = category?.name ?: "Category Name",
            style = TextStyle(
                color = MaterialTheme.colorScheme.primary,
                fontSize = MaterialTheme.typography.headlineLarge.fontSize
            ),
            modifier = Modifier.padding(24.dp)
        )
        Text(
            text = category?.description ?: "Category description text",
            style = TextStyle(
                color = MaterialTheme.colorScheme.primary,
                fontSize = MaterialTheme.typography.titleMedium.fontSize
            )
        )
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewMealDetailsScreen() {
    ComposeApplicationTheme {
        MealDetailsScreen(categoryId = null)
    }
}
