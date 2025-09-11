package com.example.composeapplication.ui.meals

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.imageLoader
import coil3.util.DebugLogger
import com.example.composeapplication.model.response.Category

@Composable
fun GetMealsCategories(onCategoryItemClick: (String) -> Unit) {
    val mealsCategoriesViewModel = viewModel<MealsCategoriesViewModel>()
    val mealsCategoryState: MealsCategoryState? =
        mealsCategoriesViewModel.mealsState.observeAsState().value
    when (mealsCategoryState) {
        is MealsCategoryState.Error -> {}
        MealsCategoryState.Loading -> {}
        is MealsCategoryState.Success -> {
            val mealCategoryList: List<Category> = mealsCategoryState.categoryList.orEmpty()
            // LazyColumn(contentPadding = PaddingValues(all = 8.dp)) { // padding from all sides of the screen not for the item
            LazyColumn {
                items(items = mealCategoryList) { mealItem ->
                    MealsCategory(category = mealItem, onCategoryItemClick = onCategoryItemClick)
                }
            }
        }

        null -> {}
    }
}

@Composable
fun MealsCategory(category: Category, onCategoryItemClick: (String) -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
            .clickable(onClick = { onCategoryItemClick.invoke(category.id) })
    ) {
        Row(modifier = Modifier.animateContentSize()) {
            val imageLoader = LocalContext.current.imageLoader.newBuilder()
                .logger(DebugLogger())
                .build()
            AsyncImage(
                model = category.imageUrl,
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(size = 88.dp)
                    .padding(4.dp)
                    .align(alignment = Alignment.CenterVertically),
                imageLoader = imageLoader
            )
            Column(
                modifier = Modifier
                    .align(alignment = Alignment.CenterVertically)
                    .fillMaxWidth(0.8f)
                    .padding(16.dp)
            ) {
                Text(text = category.name, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = if (isExpanded) 10 else 3
                )
            }
            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = "expand and collapse",
                modifier = Modifier
                    .padding(16.dp)
                    .align(if (isExpanded) Alignment.Bottom else Alignment.Top)
                    .clickable(onClick = {
                        isExpanded = !isExpanded
                    })
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewGetMealsCategory() {
    GetMealsCategories(onCategoryItemClick = {})
}
