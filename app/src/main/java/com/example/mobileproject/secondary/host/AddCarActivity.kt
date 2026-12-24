package com.example.mobileproject.secondary.host

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.entities.CarEntity
import com.example.mobileproject.main.MainActivity
import kotlinx.coroutines.launch

class AddCarActivity : AppCompatActivity() {
    private var address = ""
    private var year = ""
    private var brand = ""
    private var model = ""
    private var transmission = ""
    private var mileage = ""
    private var description = ""
    private val photos = mutableListOf<Uri>()

    private val pickPhotos = registerForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(5)
    ) { uris ->
        if (uris.isNotEmpty()) {
            photos.clear()
            photos.addAll(uris.take(5))
            updatePhotosUi()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startStep1()
    }

    private fun startStep1() {
        setContentView(R.layout.activity_add_car1)

        val etAddress = findViewById<EditText>(R.id.etAddress)
        val btnNext = findViewById<AppCompatButton>(R.id.btnNext)

        etAddress.setText(address)
        btnNext.isEnabled = address.isNotBlank()

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        etAddress.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                btnNext.isEnabled = !s.isNullOrBlank()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnNext.setOnClickListener {
            address = etAddress.text.toString().trim()
            startStep2()
        }
    }

    private fun startStep2() {
        setContentView(R.layout.activity_add_car2)

        val etYear = findViewById<EditText>(R.id.etYear)
        val etBrand = findViewById<EditText>(R.id.etBrand)
        val etModel = findViewById<EditText>(R.id.etModel)
        val spTrans = findViewById<Spinner>(R.id.spTransmission)
        val etMileage = findViewById<EditText>(R.id.etMileage)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val btnSubmit = findViewById<AppCompatButton>(R.id.btnSubmit)

        etYear.setText(year)
        etBrand.setText(brand)
        etModel.setText(model)
        etMileage.setText(mileage)
        etDesc.setText(description)

        val transmissions = listOf("Трансмиссия", "А/Т", "Механика")
        val adapter = ArrayAdapter(this, R.layout.item_spinner, transmissions).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spTrans.adapter = adapter
        if (transmission.isNotEmpty()) {
            val idx = transmissions.indexOf(transmission)
            if (idx >= 0)
                spTrans.setSelection(idx)
        }

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            startStep1()
        }

        fun validate() {
            btnSubmit.isEnabled = etYear.text.isNotBlank() &&
                    etBrand.text.isNotBlank() &&
                    etModel.text.isNotBlank() &&
                    etMileage.text.isNotBlank() &&
                    spTrans.selectedItemPosition != 0
                    // etDesc.text.isNotBlank()
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { validate() }
            override fun afterTextChanged(s: Editable?) {}
        }
        etYear.addTextChangedListener(watcher)
        etBrand.addTextChangedListener(watcher)
        etModel.addTextChangedListener(watcher)
        etMileage.addTextChangedListener(watcher)
        etDesc.addTextChangedListener(watcher)

        validate()

        btnSubmit.setOnClickListener {
            year = etYear.text.toString().trim()
            brand = etBrand.text.toString().trim()
            model = etModel.text.toString().trim()
            transmission = spTrans.selectedItem.toString()
            mileage = etMileage.text.toString().trim()
            description = etDesc.text.toString().trim()
            startStep3()
        }
    }

    private fun startStep3() {
        setContentView(R.layout.activity_add_car3)

        val btnNext = findViewById<AppCompatButton>(R.id.btnNext)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            startStep2()
        }

        findViewById<AppCompatButton>(R.id.btnPickPhotos).setOnClickListener {
            pickPhotos.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }

        updatePhotosUi()
        btnNext.isEnabled = photos.isNotEmpty()

        btnNext.setOnClickListener {
            startStep4()
        }
    }

    private fun updatePhotosUi() {
        val rv = findViewById<RecyclerView>(R.id.rvPhotos)
        rv.layoutManager = androidx.recyclerview.widget.GridLayoutManager(this, 2)
        rv.adapter = PhotosAdapter(photos)
        findViewById<AppCompatButton>(R.id.btnNext).isEnabled = photos.isNotEmpty()
    }

    private fun startStep4() {
        setContentView(R.layout.activity_add_car4)

        saveCar()

        findViewById<AppCompatButton>(R.id.btnHome).setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }
    }

    private fun saveCar() {
        lifecycleScope.launch {
            try {
                val db = AppDatabase.getInstance(this@AddCarActivity)
                val fullModel = buildString {
                    append(model)
                    if (year.isNotBlank())
                        append(" $year")
                }
                val fullDescription = buildString {
                    if (description.isNotBlank())
                        append(description)
                    if (isNotEmpty())
                        append(". ")
                    append("\nГод выпуска: $year. Пробег: $mileage км.")
                }
                db.carDao().insert(
                    CarEntity(
                        model = fullModel,
                        brand = brand,
                        price = 2500,
                        fuel = "Бензин",
                        type = transmission,
                        imageUrl = "mercedes",
                        address = address,
                        description = fullDescription
                    )
                )
            } catch (e: Exception) {
                Toast.makeText(
                    this@AddCarActivity,
                    "Не удалось добавить автомобиль. Попробуйте снова.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    class PhotosAdapter(private val items: List<Uri>) : RecyclerView.Adapter<PhotosAdapter.VH>() {
        inner class VH(v: View) : RecyclerView.ViewHolder(v) {
            val img: ImageView = v.findViewById(R.id.ivPhoto)
        }

        override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): VH {
            val v = android.view.LayoutInflater.from(parent.context).inflate(R.layout.item_car_photo, parent, false)
            return VH(v)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            holder.img.setImageURI(items[position])
        }

        override fun getItemCount() = items.size
    }
}
