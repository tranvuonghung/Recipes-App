package com.hung.cookingrecipes.controller.data

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hung.cookingrecipes.R

class RecipesButtonAdapter(
    private var listBtn : List<String>
): RecyclerView.Adapter<RecipesButtonAdapter.ViewHolderBtn>(){
    inner class ViewHolderBtn(view: View) : RecyclerView.ViewHolder(view){
        val btnTag : TextView = view.findViewById(R.id.btnTag)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderBtn {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_filter_button,parent,false)
        return ViewHolderBtn(view)
    }

    override fun onBindViewHolder(holder: ViewHolderBtn, position: Int) {
        val tag = listBtn[position]

        holder.btnTag.text = tag
    }

    override fun getItemCount(): Int = listBtn.size

    fun updateData(newList: List<String>) {
        listBtn = newList
        notifyDataSetChanged()
    }
}