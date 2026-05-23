package com.hung.cookingrecipes.controller.data

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hung.cookingrecipes.R
import com.hung.cookingrecipes.controller.data.RecipesAdapter
import com.hung.cookingrecipes.controller.data.RecipesButtonAdapter
import com.hung.cookingrecipes.controller.model.RecipesModel

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerViewListRecipes: RecyclerView
    private lateinit var recyclerViewBtn: RecyclerView

    private lateinit var recipesAdapter : RecipesAdapter

    private lateinit var tagAdapter: RecipesButtonAdapter

    private lateinit var btnSearch : Button
    private val recipesModel = RecipesModel()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSearch = findViewById(R.id.btnSearch)

        btnSearch.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
        tagAdapter = RecipesButtonAdapter(listOf())

        recyclerViewListRecipes = findViewById(R.id.recyclerViewUI)
        recyclerViewBtn = findViewById(R.id.recyclerViewBtn)

        recipesAdapter = RecipesAdapter(mutableListOf()){recipes ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("RECIPES_ID", recipes.id)
            startActivity(intent)
        }

        recyclerViewListRecipes.layoutManager = GridLayoutManager(this, 2)
        recyclerViewListRecipes.adapter = recipesAdapter

        recyclerViewBtn.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewBtn.adapter = tagAdapter

        loadRecipes()
    }

    fun loadRecipes(){
        recipesModel.fetchRecipes { response ->
            runOnUiThread {
                val recipes = response?.recipes
                println("DATA = $recipes")
                if(!recipes.isNullOrEmpty()){
                    recipesAdapter.updateData(recipes)

                    val tags = recipes
                        .flatMap { it.tags }
                        .distinct()
                        .toMutableList()

                    tags.add(0,"All")

                    tagAdapter.updateData(tags)

                }
            }
        }
    }
}