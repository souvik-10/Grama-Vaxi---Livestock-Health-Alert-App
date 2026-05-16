package com.gramavaxi.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gramavaxi.app.R
import com.gramavaxi.app.data.AnimalEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AnimalAdapter(private val onDeleteClick: (AnimalEntity) -> Unit) : 
    RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    private var animals = emptyList<AnimalEntity>()

    inner class AnimalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvBreed: TextView = itemView.findViewById(R.id.tvBreed)
        val tvNextVaccine: TextView = itemView.findViewById(R.id.tvNextVaccine)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_animal, parent, false)
        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = animals[position]
        holder.tvName.text = "${animal.name} (${animal.type})"
        holder.tvBreed.text = "Breed: ${animal.breed} | Age: ${animal.ageMonths}m"
        
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val dateStr = sdf.format(Date(animal.nextVaccineDate))
        holder.tvNextVaccine.text = "Next Vaccine: $dateStr"

        holder.btnDelete.setOnClickListener {
            onDeleteClick(animal)
        }
    }

    override fun getItemCount(): Int = animals.size

    fun setAnimals(newAnimals: List<AnimalEntity>) {
        this.animals = newAnimals
        notifyDataSetChanged()
    }
}
