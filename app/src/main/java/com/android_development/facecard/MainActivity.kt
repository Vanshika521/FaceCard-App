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
import android.content.Intent
import android.net.Uri

class MainActivity : AppCompatActivity() {

    private lateinit var img: ImageView
    private lateinit var name: TextView
    private lateinit var uname: TextView
    private lateinit var location: TextView
    private lateinit var followers: TextView
    private lateinit var following: TextView
    private lateinit var shots: TextView
    private lateinit var collections: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        img = findViewById(R.id.img)
        name = findViewById(R.id.name)
        uname = findViewById(R.id.uname)
        location = findViewById(R.id.location)
        followers = findViewById(R.id.followers)
        following = findViewById(R.id.following)
        shots = findViewById(R.id.shots)
        collections = findViewById(R.id.collections)

        val insta: ImageView = findViewById(R.id.insta)
        val facebook: ImageView = findViewById(R.id.facebook)
        val website: ImageView = findViewById(R.id.website)

        insta.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/accounts/login/"))
            startActivity(intent)
        }

        facebook.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/login/"))
            startActivity(intent)
        }

        website.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        val retrofit = Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/android-assesment/profile/main/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        api.getUser().enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                response.body()?.user?.let { user ->
                    name.text = user.name
                    uname.text = user.username
                    location.text = "${user.location.city}, ${user.location.country}"

                    followers.text = "${user.statistics.followers} Followers"
                    following.text = "${user.statistics.following} Following"

                    shots.text = "${user.statistics.activity.shots}"
                    collections.text = "${user.statistics.activity.collections}"

                    Glide.with(this@MainActivity)
                        .load(user.avatar)
                        .into(img)
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                name.text = "Failed to load data"
            }
        })
    }
}
