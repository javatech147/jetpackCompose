package com.example.composeapplication.ui.meals

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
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

    val scrollState = rememberScrollState(0)

    var profilePictureState by remember { mutableStateOf(value = MealProfilePictureState.Normal) }
    val transition = updateTransition(targetState = profilePictureState)
    val imageSizeDp by transition.animateDp(targetValueByState = { it.size })
    val imageColor by transition.animateColor(targetValueByState = { it.color })
    val borderSizeDp by transition.animateDp(targetValueByState = { it.borderSize })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Card(
            shape = CircleShape,
            border = BorderStroke(
                width = borderSizeDp,
                color = imageColor
            )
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
                    .size(size = imageSizeDp)
                    .padding(4.dp)
                    .align(alignment = Alignment.CenterHorizontally),
                imageLoader = imageLoader
            )
        }
        Button(
            onClick = {
                profilePictureState = if (profilePictureState == MealProfilePictureState.Normal) {
                    MealProfilePictureState.Expanded
                } else {
                    MealProfilePictureState.Normal
                }
            },
            modifier = Modifier.padding(16.dp)
        ) {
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

enum class MealProfilePictureState(val color: Color, val size: Dp, val borderSize: Dp) {
    Normal(color = Color.Magenta, size = 88.dp, borderSize = 4.dp),
    Expanded(color = Color.Green, size = 288.dp, borderSize = 8.dp)
}

@Composable
@Preview(showBackground = true)
fun PreviewMealDetailsScreen() {
    ComposeApplicationTheme {
        MealDetailsScreen(categoryId = null)
    }
}
