package com.separslan23.kickapparslan

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class KickHistoryAdapter(private val context: Context) : RecyclerView.Adapter<KickHistoryAdapter.ViewHolder>() {
    private val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())

    private var kickSessions: List<KickEntity> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_track, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val session = kickSessions[position]

        holder.dateTextView.text = sdf.format(Date(session.kickDate))
        holder.startTextView.text = sdf.format(Date(session.startTime))
        holder.durationTextView.text = "${session.duration} s" // Display duration in seconds
        holder.kicksTextView.text = session.kickCount.toString()
    }


    override fun getItemCount(): Int {
        return kickSessions.size
    }

    fun setSessions(sessions: List<KickEntity>) {
        kickSessions = sessions
        notifyDataSetChanged()
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dateTextView: TextView = itemView.findViewById(R.id.tv_date)
        val startTextView: TextView = itemView.findViewById(R.id.tv_start)
        val durationTextView: TextView = itemView.findViewById(R.id.tv_duration)
        val kicksTextView: TextView = itemView.findViewById(R.id.tv_kicks)
    }
}
