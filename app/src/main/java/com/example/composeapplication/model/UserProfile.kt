package com.example.composeapplication.model

import com.example.composeapplication.R

data class UserProfile(
    val name: String,
    val status: Boolean,
    val profilePicRes: Int
)

val userProfileList: List<UserProfile> = listOf(
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground),
    UserProfile("John Doe", true, R.drawable.profile_picture),
    UserProfile("Jennifer", false, R.drawable.ic_launcher_foreground)
)
