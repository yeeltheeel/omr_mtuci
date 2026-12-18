package com.example.mobileproject.data.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.carList
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.types.CarData

class BookingAdapter(
    private var bookings: List<BookingData>
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {
    inner class BookingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvModel: TextView = view.findViewById(R.id.tvCarModel)
        val tvDateStart: TextView = view.findViewById(R.id.carDateStart)
        val tvDateEnd: TextView = view.findViewById(R.id.carDateEnd)
        val statusActive: Boolean = false
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        val car = carList.find{ it.id == booking.carId } ?: CarData(0, "", "", 0, "", "", 0)
        val bookingTitle = "${car.brand} ${car.model}"
        holder.tvModel.text = bookingTitle
        holder.tvDateStart.text = booking.dateStart.toString()
        holder.tvDateEnd.text = booking.dateEnd.toString()
    }

    override fun getItemCount() = bookings.size

    fun updateItems(newItems: List<BookingData>) {
        bookings = newItems
        notifyDataSetChanged()
    }
}