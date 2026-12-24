package com.example.mobileproject.data.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.carList
import com.example.mobileproject.data.database.entities.DateTimeMapper
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.types.CarData

class BookingAdapter(
    private var bookings: List<BookingData>,
    private val onBookingClick: (BookingData) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    inner class BookingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvModel: TextView = view.findViewById(R.id.carModel)
        val tvDateStart: TextView = view.findViewById(R.id.carDateStart)
        val tvDateEnd: TextView = view.findViewById(R.id.carDateEnd)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        val car = carList.find { it.id == booking.carId }

        holder.tvModel.text = if (car != null) {
            "${car.brand} ${car.model}"
        } else {
            "Автомобиль"
        }

        holder.tvDateStart.text = "Начало аренды: ${DateTimeMapper.toDisplay(booking.dateStart)}"
        holder.tvDateEnd.text = "Аренда завершена: ${DateTimeMapper.toDisplay(booking.dateEnd)}"
        holder.tvDateEnd.visibility = if (booking.isActive) View.GONE else View.VISIBLE
        holder.tvDateStart.visibility = if (!booking.isActive) View.GONE else View.VISIBLE

        holder.itemView.setOnClickListener { onBookingClick(booking) }
    }

    override fun getItemCount() = bookings.size

    fun updateItems(newItems: List<BookingData>) {
        bookings = newItems
        notifyDataSetChanged()
    }
}
