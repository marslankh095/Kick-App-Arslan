package com.separslan23.kickapparslan

import com.separslan23.kickapparslan.databinding.ActivityHomeBinding
import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import android.content.Intent

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var kickDao: KickDao
    private lateinit var mContext: Context
    private val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())

    private var currentSessionStartTime: Long = 0
    private var mKickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mContext = this

        val appDatabase = (application as MyApplication).appDatabase
        kickDao = appDatabase.kickDao()

        initViews()

        binding.btnStart.setOnClickListener {
            startNewSession()
        }

        binding.btnKick.setOnClickListener {
            stateFragment()
            binding.progressView.setProgress(mKickCount, false)
            binding.tvProgress.text = "$mKickCount"
            if (mKickCount == 1) {
                currentSessionStartTime = System.currentTimeMillis()
                binding.tvFirst.text = sdf.format(Date())
            }
            binding.tvLast.text = sdf.format(Date())

            if (mKickCount == 10) {
                binding.tvNote.text = getString(R.string.intruction_4)
            }
        }

        binding.btnDone.setOnClickListener {
            endCurrentSession()
        }

        binding.btnRefresh.setOnClickListener {
            mKickCount = 0
            binding.tvFirst.text = "-"
            binding.tvLast.text = "-"
            binding.progressView.setProgress(mKickCount, false)
            binding.tvProgress.text = "$mKickCount"
            binding.controlView.visibility = View.INVISIBLE
            binding.btnStart.visibility = View.VISIBLE
        }
    }

    private fun initViews() {
        binding.tvNote.text = getString(R.string.intruction_2)
        binding.controlView.visibility = View.VISIBLE
        binding.btnStart.visibility = View.INVISIBLE
    }

    private fun startNewSession() {

        currentSessionStartTime = System.currentTimeMillis()
        mKickCount = 0
        binding.progressView.setProgress(mKickCount, false)
        binding.tvProgress.text = "$mKickCount"
        binding.btnStart.visibility = View.INVISIBLE
        binding.controlView.visibility = View.VISIBLE
        binding.tvNote.text = getString(R.string.intruction_2)


    }

    private fun endCurrentSession() {
        val endTime = System.currentTimeMillis()
        val durationMillis = endTime - currentSessionStartTime
        val durationSeconds = durationMillis / 1000 // Convert milliseconds to seconds

        val session = KickEntity(
            kickDate = currentSessionStartTime, // This sets the kickDate to the start time of the session
            startTime = currentSessionStartTime,
            endTime = endTime,
            duration = durationSeconds, // Save the duration in seconds
            kickCount = mKickCount
        )

        lifecycleScope.launch(Dispatchers.IO) {
            kickDao.insertKick(session)


        }

        binding.tvLast.text = sdf.format(Date(endTime))
        binding.controlView.visibility = View.INVISIBLE
        binding.btnStart.visibility = View.VISIBLE

        val intent = Intent(this, History::class.java)
        startActivity(intent)
        finish() // Close the splash activity so it's not accessible via the back button

    }

    private fun stateFragment() {
        mKickCount++
    }
}