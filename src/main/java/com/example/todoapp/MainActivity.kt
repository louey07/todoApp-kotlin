package com.example.todoapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private var requestQueue: RequestQueue? = null
    private lateinit var recyclerView: RecyclerView
    private val todoList = mutableListOf<Todo>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize Volley
        requestQueue = Volley.newRequestQueue(this)

        // Load todos from API
        jsonParse()

        // Set up button to load saved todo
        findViewById<Button>(R.id.btnLoadSaved).setOnClickListener {
            loadSavedTodo()
        }
    }

    private fun jsonParse() {
        val url = "https://jsonplaceholder.typicode.com/todos"

        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    for (i in 0 until response.length()) {
                        val todoObject = response.getJSONObject(i)
                        val todo = Todo(
                            userId = todoObject.getInt("userId"),
                            id = todoObject.getInt("id"),
                            title = todoObject.getString("title"),
                            completed = todoObject.getBoolean("completed")
                        )
                        todoList.add(todo)
                    }

                    // Setup RecyclerView with adapter
                    val adapter = TodoAdapter(todoList) { todo ->
                        saveTodoToSharedPreferences(todo)
                    }
                    recyclerView.adapter = adapter

                } catch (e: JSONException) {
                    e.printStackTrace()
                    Toast.makeText(this, "Error parsing data", Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                error.printStackTrace()
                Toast.makeText(this, "Error loading data: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        )

        requestQueue?.add(request)
    }

    private fun saveTodoToSharedPreferences(todo: Todo) {
        val sharedPreferences = getSharedPreferences("saved_todo", MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        editor.putInt("id", todo.id)
        editor.putInt("userId", todo.userId)
        editor.putString("title", todo.title)
        editor.putBoolean("completed", todo.completed)

        editor.apply()

        Toast.makeText(this, "Todo saved!", Toast.LENGTH_SHORT).show()
    }

    private fun loadSavedTodo() {
        val sharedPreferences = getSharedPreferences("saved_todo", MODE_PRIVATE)

        val id = sharedPreferences.getInt("id", -1)
        if (id == -1) {
            Toast.makeText(this, "No saved todo found", Toast.LENGTH_SHORT).show()
            return
        }

        val userId = sharedPreferences.getInt("userId", 0)
        val title = sharedPreferences.getString("title", "") ?: ""
        val completed = sharedPreferences.getBoolean("completed", false)

        val savedTodo = Todo(userId, id, title, completed)

        // Start DetailActivity to show saved todo
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("todo", savedTodo)
        }
        startActivity(intent)
    }
}