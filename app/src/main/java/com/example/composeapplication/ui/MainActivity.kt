package com.example.composeapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil3.compose.AsyncImage
import com.example.composeapplication.model.UserProfile
import com.example.composeapplication.model.userProfileList
import com.example.composeapplication.ui.theme.ComposeApplicationTheme
import com.example.composeapplication.ui.theme.lightGreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeApplicationTheme {
                UserApplication()
            }
        }
    }
}

@Composable
fun UserApplication(userProfiles: List<UserProfile> = userProfileList) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "user_list") {
        composable(route = "user_list") {
            MainScreen(userProfiles, navController)
        }
        // Define route with argument
        composable(
            route = "user_profile/{userId}",        // Create deeplink that will accept userId
            arguments = listOf(navArgument(name = "userId") { // pass userId to the arguments
                type = NavType.IntType // Define type of passed argument. here userId of Int type
            })
        ) { navBackStackEntry ->
            // Get userId from backStackEntry arguments and pass it to UserProfileDetailsScreen
            UserProfileDetailsScreen(
                userId = navBackStackEntry.arguments?.getInt("userId") ?: 0,
                navController
            )
        }
    }
}


@Composable
fun MainScreen(userProfileList: List<UserProfile>, navController: NavHostController?) {
    Scaffold(topBar = {
        AppBar(
            title = "User List",
            imageVector = Icons.Default.Home
        ) {}
    }) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(paddingValues = innerPadding)) {
            items(items = userProfileList) { userProfile ->
                ProfileCard(userProfile = userProfile) {
                    navController?.navigate(route = "user_profile/${userProfile.id}")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(title: String, imageVector: ImageVector, onBackNavClick: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            Icon(
                imageVector = imageVector,
                contentDescription = "Home",
                modifier = Modifier
                    .padding(start = 12.dp)
                    .clickable(onClick = { onBackNavClick.invoke() })
            )
        },
        title = { Text(title, modifier = Modifier.padding(horizontal = 24.dp)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White
        )
    )
}

@Composable
fun ProfileCard(userProfile: UserProfile, onCardItemClicked: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
            .fillMaxWidth()
            .wrapContentHeight(align = Alignment.Top),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        onClick = { onCardItemClicked.invoke() }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            ProfilePicture(
                imageUrl = userProfile.imageUrl,
                onlineStatus = userProfile.status,
                size = 72.dp
            )
            ProfileContent(
                name = userProfile.name,
                onlineStatus = userProfile.status,
                alignment = Alignment.Start
            )
        }
    }
}

@Composable
fun ProfilePicture(imageUrl: String, onlineStatus: Boolean, size: Dp) {
    Card(
        shape = CircleShape,
        border = BorderStroke(
            width = 2.dp,
            color = if (onlineStatus) MaterialTheme.colorScheme.lightGreen else Color.Red
        ),
        modifier = Modifier.padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Profile Picture",
            modifier = Modifier.size(size = size)
        )
    }
}

@Composable
fun ProfileContent(name: String, onlineStatus: Boolean, alignment: Alignment.Horizontal) {
    Column(
        modifier = Modifier
            .padding(8.dp),
        horizontalAlignment = alignment
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.titleLarge,
            color = Color.Black.copy(if (onlineStatus) 1f else 0.5f)
        )
        Text(
            text = if (onlineStatus) "Active now" else "Offline",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Black.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun UserProfileDetailsScreen(userId: Int, navController: NavHostController?) {
    val userProfile = userProfileList.first { it.id == userId }
    Scaffold(topBar = {
        AppBar(
            title = userProfile.name,
            imageVector = Icons.AutoMirrored.Filled.ArrowBack
        ) {
            navController?.navigateUp()
        }
    }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            ProfilePicture(
                imageUrl = userProfile.imageUrl,
                onlineStatus = userProfile.status,
                size = 200.dp
            )
            ProfileContent(
                name = userProfile.name,
                onlineStatus = userProfile.status,
                alignment = Alignment.CenterHorizontally
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileDetailsScreenPreview() {
    ComposeApplicationTheme {
        UserProfileDetailsScreen(userId = 0, navController = null)
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    ComposeApplicationTheme {
        MainScreen(userProfileList, navController = null)
    }
}
