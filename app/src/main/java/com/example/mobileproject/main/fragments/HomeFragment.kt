package com.example.mobileproject.main.fragments

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.SearchView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.adapters.CarAdapter
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.carList
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.entities.toCarData
import com.example.mobileproject.data.types.CurrentUser
import com.example.mobileproject.secondary.BookActivity
import com.example.mobileproject.secondary.DetailsActivity
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.activity_main) {
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var contentLayout: View
    private lateinit var carAdapter: CarAdapter
    private var allCars: List<CarData> = emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_view)
        progressBar = view.findViewById(R.id.progressBar)
        errorLayout = view.findViewById(R.id.errorLayout)
        contentLayout = view.findViewById(R.id.content_layout)
        val searchView = view.findViewById<SearchView>(R.id.search_view)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        carAdapter = CarAdapter(
            emptyList(),
            onDetailsClick = { car ->
                val intent = Intent(requireContext(), DetailsActivity::class.java)
                intent.putExtra("car_id", car.id)
                startActivity(intent)
            },
            onBookClick = { car ->
                val intent = Intent(requireContext(), BookActivity::class.java)
                intent.putExtra("car_id", car.id)
                startActivity(intent)
            }
        )
        recyclerView.adapter = carAdapter

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrBlank())
                    filterCars(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrBlank())
                    carAdapter.updateCars(allCars)
                else filterCars(newText)
                return true
            }
        })

        view.findViewById<Button>(R.id.btnRetry).setOnClickListener {
            loadCars()
        }

        loadCars()
    }

    private fun loadCars() {
        progressBar.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        recyclerView.visibility = View.GONE

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val cars = AppDatabase.getInstance(requireContext())
                    .carDao()
                    .getAll()
                    .map { it.toCarData() }

                allCars = cars
                carAdapter.updateCars(allCars)

                progressBar.visibility = View.GONE
                if (allCars.isEmpty()) {
                    errorLayout.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                android.util.Log.e("HomeFragment", "loadCars error", e)
                progressBar.visibility = View.GONE
                errorLayout.visibility = View.VISIBLE
            }
        }
    }

    private fun filterCars(query: String) {
        val filtered = allCars.filter {
            it.brand.contains(query, ignoreCase = true) || it.model.contains(query, ignoreCase = true)
        }
        if (filtered.isEmpty()) {
            Toast.makeText(
                requireContext(),
                "Не удалось выполнить поиск. Попробуйте снова",
                Toast.LENGTH_SHORT
            ).show()
            carAdapter.updateCars(emptyList())
        } else {
            carAdapter.updateCars(filtered)
        }
    }
}