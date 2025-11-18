package com.example.todoapp

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TodoAdapter(
    private val todos: List<Todo>,
    private val onSaveClick: (Todo) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnSave: Button = itemView.findViewById(R.id.btnSave)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = todos[position]

        holder.tvTitle.text = todo.title
        holder.tvStatus.text = if (todo.completed) "Status: Completed" else "Status: Pending"
        holder.tvStatus.setTextColor(
            if (todo.completed) Color.parseColor("#4CAF50") else Color.parseColor("#F44336")
        )

        holder.btnSave.setOnClickListener {
            onSaveClick(todo)
        }
    }

    override fun getItemCount(): Int = todos.size
}