package com.example.internshipapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // RecyclerView setup
        val taskRecyclerView = findViewById<RecyclerView>(R.id.taskRecyclerView)
        taskRecyclerView.layoutManager = LinearLayoutManager(this)

        val tasks = listOf(
            Task("Project Setup", "Initial project configuration and layout design"),
            Task("Login Implementation", "Implementing login logic and user authentication"),
            Task("Dashboard UI", "Creating the home dashboard with task list"),
            Task("Profile Module", "User profile management and settings"),
            Task("Final Testing", "Bug fixing and performance optimization")
        )

        val adapter = TaskAdapter(tasks)
        taskRecyclerView.adapter = adapter

        // Profile Button Navigation
        findViewById<Button>(R.id.profileBtn).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
