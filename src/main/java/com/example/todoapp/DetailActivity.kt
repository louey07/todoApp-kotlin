package com.example.todoapp

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val todo = intent.getParcelableExtra<Todo>("todo")

        if (todo != null) {
            findViewById<TextView>(R.id.tvDetailTitle).text = "Title: ${todo.title}"

            val statusText = "Status: ${if (todo.completed) "Completed" else "Pending"}"
            findViewById<TextView>(R.id.tvDetailStatus).text = statusText
            findViewById<TextView>(R.id.tvDetailStatus).setTextColor(
                if (todo.completed) Color.parseColor("#4CAF50") else Color.parseColor("#F44336")
            )

            findViewById<TextView>(R.id.tvUserId).text = "User ID: ${todo.userId}"
        } else {
            findViewById<TextView>(R.id.tvDetailTitle).text = "No todo data found"
        }
    }
}