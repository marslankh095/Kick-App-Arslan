package com.separslan23.kickapparslan

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.separslan23.kickapparslan.databinding.ActivityHistoryBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class History : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private var kickDao: KickDao? = null // Initialize as nullable type
    private lateinit var mContext: Context
    private val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())

    private lateinit var adapter: KickHistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize the adapter
        adapter = KickHistoryAdapter(this)
        binding.lvHistory.adapter = adapter

        // Initialize the kickDao using the database instance if it's not null
        val appDatabase = (application as MyApplication).appDatabase
        kickDao = appDatabase.kickDao()
        // Proceed only if kickDao is not null
        kickDao?.let {
            // Load data from Room and update the adapter
            lifecycleScope.launch(Dispatchers.IO) {
                val sessions = it.getAllKicks()
                withContext(Dispatchers.Main) {
                    adapter.setSessions(sessions)
                }
            }
        }
    }

    override fun onBackPressed() {
        // Create an intent to open the MainActivity
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)

        // Finish the current activity (HomeActivity)
        finish()
    }
}
