package com.example.lab9rmp

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lab9rmp.data.CatDatabase
import com.example.lab9rmp.data.CatRepository
import com.example.lab9rmp.databinding.ActivityMainBinding
import com.example.lab9rmp.network.RetrofitClient
import com.example.lab9rmp.ui.CatAdapter
import com.example.lab9rmp.ui.CatViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var catAdapter: CatAdapter

    private val viewModel: CatViewModel by viewModels {
        val database = CatDatabase.getDatabase(this)
        val repository = CatRepository(database.catDao(), RetrofitClient.api)
        CatViewModel.Factory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeViewModel()

        viewModel.fetchCats()
    }

    private fun setupRecyclerView() {
        catAdapter = CatAdapter(emptyList())
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = catAdapter
        }
    }

    private fun observeViewModel() {
        binding.progressBar.visibility = View.VISIBLE
        viewModel.cats.observe(this) { cats ->
            binding.progressBar.visibility = View.GONE
            catAdapter.updateCats(cats)
        }
    }
}