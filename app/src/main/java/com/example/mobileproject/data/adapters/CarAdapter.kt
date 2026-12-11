package com.example.mobileproject.data.adapters

import android.graphics.Typeface
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.types.CarData

class CarAdapter(
    private var cars: List<CarData>,
    private val onDetailsClick: (CarData) -> Unit,
    private val onBookClick: (CarData) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivImage: ImageView = view.findViewById(R.id.ivCarImage)
        val tvModel: TextView = view.findViewById(R.id.tvCarModel)
        val tvBrand: TextView = view.findViewById(R.id.tvCarBrand)
        val tvType: TextView = view.findViewById(R.id.tvCarType)
        val tvFuel: TextView = view.findViewById(R.id.tvCarFuel)
        val tvPrice: TextView = view.findViewById(R.id.tvCarPrice)
        val btnDetails: Button = view.findViewById(R.id.btnDetails)
        val btnBook: Button = view.findViewById(R.id.btnBook)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.tvModel.text = car.model
        holder.tvBrand.text = car.brand
        holder.tvFuel.text = car.fuel
        holder.tvType.text = car.type

        val priceText = "${car.price}₽ в день"
        val spannable = SpannableString(priceText)
        val darkGray = ContextCompat.getColor(holder.itemView.context, R.color.dark_gray)
        val gray = ContextCompat.getColor(holder.itemView.context, R.color.gray)
        spannable.setSpan(
            ForegroundColorSpan(darkGray),
            0, priceText.indexOf("₽") + 1,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            0, priceText.indexOf("₽") + 1,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        spannable.setSpan(
            ForegroundColorSpan(gray),
            priceText.indexOf("₽") + 1, priceText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        holder.tvPrice.text = spannable
        holder.ivImage.setImageResource(car.imageUrl)

        holder.btnDetails.setOnClickListener { onDetailsClick(car) }
        holder.btnBook.setOnClickListener { onBookClick(car) }
    }

    override fun getItemCount() = cars.size

    fun updateCars(newCars: List<CarData>) {
        cars = newCars
        notifyDataSetChanged()
    }
}