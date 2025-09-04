package com.android_development.facecard

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var imgAvatar: ImageView
    private lateinit var txtName: TextView
    private lateinit var txtUsername: TextView
    private lateinit var txtLocation: TextView
    private lateinit var txtStats: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imgAvatar = findViewById(R.id.imgAvatar)
        txtName = findViewById(R.id.txtName)
        txtUsername = findViewById(R.id.txtUsername)
        txtLocation = findViewById(R.id.txtLocation)
        txtStats = findViewById(R.id.txtStats)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/android-assesment/profile/main/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        api.getUser().enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                response.body()?.user?.let { user ->
                    txtName.text = user.name
                    txtUsername.text = user.username
                    txtLocation.text = "${user.location.city}, ${user.location.country}"
                    txtStats.text = "${user.statistics.followers} Followers • ${user.statistics.following} Following"

                    Glide.with(this@MainActivity).load(user.avatar).into(imgAvatar)
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                txtName.text = "Failed to load data"
            }
        })
    }
}
