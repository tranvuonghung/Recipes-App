package com.hung.cookingrecipes.controller.data

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.hung.cookingrecipes.R
import com.hung.cookingrecipes.controller.model.Recipes

class RecipesAdapter(
    private var listRecipes: List<Recipes>,
    private val onItemClick: (Recipes) -> Unit
): RecyclerView.Adapter<RecipesAdapter.ViewHolder>() {

    inner class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val imgRecipes : ImageView = view.findViewById(R.id.imageRecipes)
        val txtName: TextView = view.findViewById(R.id.txtName)
        val txtRating : TextView = view.findViewById(R.id.txtRate)
        val txtTime: TextView = view.findViewById(R.id.txtTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_dish,parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipes = listRecipes[position]

        holder.txtName.text = recipes.name
        holder.txtTime.text = "${recipes.cookTimeMinutes} min"
        holder.txtRating.text = "${recipes.rating}"

        holder.imgRecipes.load(recipes.image){
            crossfade(true)
        }

        holder.itemView.setOnClickListener {
            onItemClick(recipes)
        }
    }

    override fun getItemCount(): Int = listRecipes.size

    fun updateData(newList: List<Recipes>){
        listRecipes = newList
        notifyDataSetChanged()
    }
}