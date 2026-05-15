package com.example.gramayatri.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gramayatri.databinding.ItemRouteBinding
import com.example.gramayatri.models.BusRoute

class RouteAdapter(
    private val routes: List<BusRoute>,
    private val onClick: (BusRoute) -> Unit
) : RecyclerView.Adapter<RouteAdapter.RouteViewHolder>() {

    inner class RouteViewHolder(val binding: ItemRouteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val binding = ItemRouteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RouteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        val route = routes[position]
        holder.binding.tvRouteName.text = route.routeName
        holder.binding.tvRouteStops.text = "${route.fromVillage} → ${route.toVillage}"
        holder.itemView.setOnClickListener { onClick(route) }
    }

    override fun getItemCount() = routes.size
}