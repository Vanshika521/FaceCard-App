package com.android_development.facecard

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
        @GET("data.json")
        fun getUser(): Call<UserResponse>
}
