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

class SearchAdapter(
    private var search: List<Recipes>,
    private val onItemClick: (Recipes) -> Unit
): RecyclerView.Adapter<SearchAdapter.SeachViewHolder>() {
    class SeachViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val imageSearch = itemView.findViewById<ImageView>(R.id.imageSearch)
        val txtName = itemView.findViewById<TextView>(R.id.textNameSearch)
        val txtRating = itemView.findViewById<TextView>(R.id.textRattingSearch)
        val txtCookTimeMinutes = itemView.findViewById<TextView>(R.id.textCookTimeMinutesSearch)
        val txtCuisine = itemView.findViewById<TextView>(R.id.textCuisineSearch)
        val txtCaloriesPerServing = itemView.findViewById<TextView>(R.id.textCaloriesPerServingSearch)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeachViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_search, parent, false)
        return SeachViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeachViewHolder, position: Int) {
        val searchRecipes = search[position]

        holder.txtName.text = searchRecipes.name
        holder.txtRating.text = "${searchRecipes.rating}"
        holder.txtCookTimeMinutes.text = "${searchRecipes.cookTimeMinutes}"
        holder.txtCuisine.text = searchRecipes.cuisine
        holder.txtCaloriesPerServing.text = "${searchRecipes.caloriesPerServing}"

        holder.imageSearch.load(searchRecipes.image){
            crossfade(true)
        }

        holder.itemView.setOnClickListener {
            onItemClick(searchRecipes)
        }
    }

    override fun getItemCount(): Int = search.size

    fun updateData(newSearch: List<Recipes>) {
        search = newSearch
        notifyDataSetChanged()
    }
}