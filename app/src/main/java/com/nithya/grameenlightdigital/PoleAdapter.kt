package com.nithya.grameenlightdigital

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PoleAdapter(
    private val poles: List<Pole>,
    private val onClick: (Pole) -> Unit
) : RecyclerView.Adapter<PoleAdapter.PoleViewHolder>() {

    inner class PoleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val poleId: TextView = itemView.findViewById(R.id.tvPoleId)
        val indicator: View = itemView.findViewById(R.id.viewIndicator)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PoleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pole_map, parent, false)
        return PoleViewHolder(view)
    }

    override fun onBindViewHolder(holder: PoleViewHolder, position: Int) {
        val pole = poles[position]
        holder.poleId.text = pole.poleId

        val color = when (pole.status) {
            "Fused" -> Color.parseColor("#F44336")
            "ON in Daytime" -> Color.parseColor("#FFC107")
            else -> Color.parseColor("#4CAF50")
        }
        holder.indicator.background = android.graphics.drawable.GradientDrawable().apply {
            shape = android.graphics.drawable.GradientDrawable.OVAL
            setColor(color)
        }
        holder.itemView.setOnClickListener { onClick(pole) }
    }

    override fun getItemCount() = poles.size
}