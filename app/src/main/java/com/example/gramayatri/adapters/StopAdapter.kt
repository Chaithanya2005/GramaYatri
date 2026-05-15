package com.example.gramayatri.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gramayatri.databinding.ItemPingBinding
import com.example.gramayatri.models.BusPing
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StopAdapter(private val pings: List<BusPing>) :
    RecyclerView.Adapter<StopAdapter.PingViewHolder>() {

    inner class PingViewHolder(val binding: ItemPingBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PingViewHolder {
        val binding = ItemPingBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PingViewHolder, position: Int) {
        val ping = pings[position]
        holder.binding.tvPingStatus.text = ping.status
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        holder.binding.tvPingTime.text = sdf.format(Date(ping.timestamp))
    }

    override fun getItemCount() = pings.size
}