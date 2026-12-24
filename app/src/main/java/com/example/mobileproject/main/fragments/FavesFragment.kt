package com.example.mobileproject.main.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.adapters.BookingAdapter
import com.example.mobileproject.data.adapters.CarAdapter
import com.example.mobileproject.data.adapters.FaveAdapter
import com.example.mobileproject.data.carList
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.favesList
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.types.CurrentUser
import com.example.mobileproject.secondary.BookActivity
import com.example.mobileproject.secondary.DetailsActivity
import kotlinx.coroutines.launch

class FavesFragment : Fragment(R.layout.activity_favorites) {
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var favAdapter: FaveAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_view)
        progressBar = view.findViewById(R.id.progressBar)
        errorLayout = view.findViewById(R.id.errorLayout)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        favAdapter = FaveAdapter(
            emptyList(),
            onDetailsClick = { car ->
                val i = Intent(requireContext(), DetailsActivity::class.java)
                i.putExtra("car_id", car.id)
                startActivity(i)
            },
            onBookClick = { car ->
                val i = Intent(requireContext(), BookActivity::class.java)
                i.putExtra("car_id", car.id)
                startActivity(i)
            }
        )
        recyclerView.adapter = favAdapter

        loadFavorites()
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun loadFavorites() {
        progressBar.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        recyclerView.visibility = View.GONE

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val userId = CurrentUser.get(requireContext()).id
                val favIds = AppDatabase.getInstance(requireContext())
                    .favoriteDao()
                    .getAllForUser(userId)
                    .map { it.carId }

                val favorites = carList.filter { it.id in favIds }

                if (favorites.isEmpty()) {
                    errorLayout.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                } else {
                    favAdapter.updateItems(favorites)
                    errorLayout.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                errorLayout.visibility = View.VISIBLE
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }
}
