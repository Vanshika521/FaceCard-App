package com.android_development.facecard

data class UserResponse(
    val user: User
)

data class User(
    val username: String,
    val name: String,
    val avatar: String,
    val location: Location,
    val statistics: Statistics
)

data class Location(
    val city: String,
    val country: String
)

data class Statistics(
    val followers: Int,
    val following: Int,
    val activity: Activity
)

data class Activity(
    val shots: Int,
    val collections: Int
)
