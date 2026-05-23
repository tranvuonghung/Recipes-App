package com.hung.cookingrecipes.controller.data

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hung.cookingrecipes.R
import com.hung.cookingrecipes.controller.model.UiState
import com.hung.cookingrecipes.controller.network.RetrofitClient

class SearchActivity: AppCompatActivity() {

    private lateinit var editSearch : EditText
    private lateinit var progressBar: ProgressBar
    private lateinit var tvMessage: TextView
    private lateinit var rvRecipes: RecyclerView
    private lateinit var adapter: SearchAdapter

    private lateinit var btnExit : ImageButton
    private lateinit var controller : SearchController
    private val handle = Handler(Looper.getMainLooper())
    private var searchRunnable : Runnable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.search_activity)

        editSearch = findViewById(R.id.editText)
        progressBar = findViewById(R.id.progressBar)
        tvMessage = findViewById(R.id.tvMessage)
        rvRecipes = findViewById(R.id.rvRecipes)
        btnExit = findViewById(R.id.btnExit)

        btnExit.setOnClickListener {
            finish()
        }

        adapter = SearchAdapter(emptyList()){ recipes ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("RECIPES_ID", recipes.id)
            startActivity(intent)
        }
        rvRecipes.layoutManager = LinearLayoutManager(this)
        rvRecipes.adapter = adapter

        controller = SearchController(RetrofitClient.apiService)

        loadRecipes()
        setupSearch()
    }


    private fun loadRecipes(){
        controller.getSearch { state ->
            renderState(state)
        }
    }

    private fun setupSearch(){
        editSearch.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun afterTextChanged(s: Editable?) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchRunnable?.let { handle.removeCallbacks(it) }

                searchRunnable = Runnable{
                    controller.searchRecipes(s.toString().trim()){ state ->
                        renderState(state)
                    }
                }

                handle.postDelayed(searchRunnable!!, 500)

            }
        })
    }
    private fun renderState(state: UiState) {
        when (state) {
            is UiState.Loading -> {
                progressBar.visibility = View.VISIBLE
                tvMessage.visibility = View.GONE
                rvRecipes.visibility = View.GONE
            }

            is UiState.Success -> {
                progressBar.visibility = View.GONE
                tvMessage.visibility = View.GONE
                rvRecipes.visibility = View.VISIBLE
                adapter.updateData(state.data)
            }

            is UiState.Empty -> {
                progressBar.visibility = View.GONE
                tvMessage.visibility = View.VISIBLE
                rvRecipes.visibility = View.GONE
                tvMessage.text = state.message
            }

            is UiState.Error -> {
                progressBar.visibility = View.GONE
                tvMessage.visibility = View.VISIBLE
                rvRecipes.visibility = View.GONE
                tvMessage.text = state.message
            }
        }
    }
}