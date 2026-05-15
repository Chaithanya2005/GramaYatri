package com.example.gramayatri.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.example.gramayatri.adapters.StopAdapter
import com.example.gramayatri.databinding.ActivityRouteDetailBinding
import com.example.gramayatri.models.BusPing
import com.example.gramayatri.utils.Constants

class RouteDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRouteDetailBinding
    private val pingList = mutableListOf<BusPing>()
    private lateinit var adapter: StopAdapter
    private var routeId = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRouteDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        routeId = intent.getStringExtra("routeId") ?: ""
        binding.tvRouteTitle.text = intent.getStringExtra("routeName") ?: "Route"

        adapter = StopAdapter(pingList)
        binding.rvPings.layoutManager = LinearLayoutManager(this)
        binding.rvPings.adapter = adapter

        binding.btnArrived.setOnClickListener { sendPing("Bus Arrived") }
        binding.btnPassed.setOnClickListener { sendPing("Bus Passed") }
        binding.btnOnBus.setOnClickListener { sendPing("I am on the bus") }

        listenForPings()
    }

    private fun sendPing(status: String) {
        val db = FirebaseDatabase.getInstance()
            .getReference(Constants.PINGS)
        val pingId = db.push().key ?: return
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"

        val ping = BusPing(
            pingId = pingId,
            routeId = routeId,
            stopName = "Current Stop",
            status = status,
            timestamp = System.currentTimeMillis(),
            userId = uid
        )

        db.child(routeId).child(pingId).setValue(ping)
            .addOnSuccessListener {
                Toast.makeText(this,
                    "Ping sent: $status",
                    Toast.LENGTH_SHORT).show()
            }
    }

    private fun listenForPings() {
        FirebaseDatabase.getInstance()
            .getReference(Constants.PINGS)
            .child(routeId)
            .orderByChild("timestamp")
            .limitToLast(20)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    pingList.clear()
                    for (child in snapshot.children) {
                        val ping = child.getValue(BusPing::class.java)
                        if (ping != null) pingList.add(0, ping)
                    }
                    adapter.notifyDataSetChanged()
                }
                override fun onCancelled(error: DatabaseError) {}
            })
    }
}