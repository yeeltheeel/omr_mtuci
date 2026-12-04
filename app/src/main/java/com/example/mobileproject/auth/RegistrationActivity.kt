package com.example.mobileproject.auth

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.mobileproject.R
import com.google.android.material.datepicker.CalendarConstraints
import com.google.android.material.datepicker.DateValidatorPointBackward
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class RegistrationActivity : AppCompatActivity() {
    private var email = ""
    private var password = ""
    private var surname = ""
    private var name = ""
    private var patronim = ""
    private var birthdate = ""
    private var gender = ""
    private var licenseNumber = ""
    private var licenseDate = ""
    private var licenseUri: Uri? = null
    private var passportUri: Uri? = null

    private val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    private val pickAvatarImage = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            val iv = findViewById<ImageView>(R.id.iv_avatar)
            iv.setImageURI(uri)
            iv.imageTintList = null
            iv.scaleType = ImageView.ScaleType.CENTER_CROP
        }
    }

    private val pickLicenseImage = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            licenseUri = uri
            findViewById<TextView>(R.id.tv_license_name).text = getFileName(uri)
        }
    }

    private val pickPassportImage = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            passportUri = uri
            findViewById<TextView>(R.id.tv_passport_name).text = getFileName(uri)
        }
    }

    private fun getFileName(uri: Uri): String {
        var result: String? = null
        if (uri.scheme == "content") {
            val cursor = contentResolver.query(uri, null, null, null, null)
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (index != -1) {
                        result = cursor.getString(index)
                    }
                }
            } finally {
                cursor?.close()
            }
        }
        if (result == null) {
            result = uri.path
            val cut = result?.lastIndexOf('/')
            if (cut != null && cut != -1) {
                result = result.substring(cut + 1)
            }
        }
        return result ?: "Файл выбран"
    }

    private fun showDatePicker(target: TextView, title: String) {
        val constraintsBuilder = CalendarConstraints.Builder()
            .setValidator(DateValidatorPointBackward.now())

        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText(title)
            .setCalendarConstraints(constraintsBuilder.build())
            .build()
        picker.addOnPositiveButtonClickListener { selectedDateUtcMillis ->
            val calendar = Calendar.getInstance().apply {
                time = Date(selectedDateUtcMillis)
            }
            target.text = dateFormatter.format(calendar.time)
        }
        picker.show(supportFragmentManager, "date_picker")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startStep1()
    }

    private fun startStep1(){
        setContentView(R.layout.activity_register1)

        val newEmail = findViewById<EditText>(R.id.fld_reg_email)
        val newPass = findViewById<EditText>(R.id.fld_reg_pass)
        val newRepPass = findViewById<EditText>(R.id.fld_reg_rep_pass)
        val cbAgree = findViewById<CheckBox>(R.id.chk_reg1)

        newEmail.setText(email)
        newPass.setText(password)
        newRepPass.setText(password)

        findViewById<TextView>(R.id.btn_reg1_back).setOnClickListener {
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.btn_reg1_next).setOnClickListener {
            val newEmailStr = newEmail.text.toString().trim()
            val mainPass = newPass.text.toString()
            val repPass = newRepPass.text.toString()

            if (newEmailStr.isEmpty() || mainPass.isEmpty() || repPass.isEmpty()) {
                Toast.makeText(
                    this,
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(newEmailStr).matches()) {
                Toast.makeText(
                    this,
                    "Введите корректный адрес электронной почты",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (mainPass != repPass) {
                Toast.makeText(
                    this,
                    "Пароли не совпадают",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!cbAgree.isChecked) {
                Toast.makeText(
                    this,
                    "Необходимо согласиться с условиями обслуживания и политикой конфиденциальности",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            email = newEmailStr
            password = mainPass
            startStep2()
        }
    }

    private fun startStep2(){
        setContentView(R.layout.activity_register2)

        val newSurname = findViewById<EditText>(R.id.fld_reg_surname)
        val newName = findViewById<EditText>(R.id.fld_reg_name)
        val newPatronim = findViewById<EditText>(R.id.fld_reg_patron)
        val newBirthdate = findViewById<EditText>(R.id.fld_reg_birthday)
        val rgGender = findViewById<RadioGroup>(R.id.rad_grp_gender)

        newSurname.setText(surname)
        newName.setText(name)
        newPatronim.setText(patronim)
        newBirthdate.setText(birthdate)

        if (gender == "Мужской")
            rgGender.check(R.id.rad_btn_gender_1)
        else if (gender == "Женский")
            rgGender.check(R.id.rad_btn_gender_2)

        findViewById<TextView>(R.id.btn_reg2_back).setOnClickListener {
            startStep1()
        }

        newBirthdate.setOnClickListener {
            showDatePicker(newBirthdate, "Выбор даты рождения")
        }

        findViewById<Button>(R.id.btn_reg2_next).setOnClickListener {
            val newSurnameStr = newSurname.text.toString().trim()
            val newNameStr = newName.text.toString().trim()
            val newPatronimStr = newPatronim.text.toString().trim()
            val newBirthdateStr = newBirthdate.text.toString().trim()

            if (newSurnameStr.isEmpty() || newNameStr.isEmpty() || newPatronimStr.isEmpty() ||
                newBirthdateStr.isEmpty() || rgGender.checkedRadioButtonId == -1
            ) {
                Toast.makeText(
                    this,
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val datePattern = Regex("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$")
            if (!datePattern.matches(newBirthdateStr)) {
                Toast.makeText(
                    this,
                    "Введите корректную дату рождения (DD/MM/YYYY)",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val selectedId = rgGender.checkedRadioButtonId
            val selectedButton = findViewById<RadioButton>(selectedId)
            gender = if (selectedButton.id == R.id.rad_btn_gender_1) "Мужской" else "Женский"

            surname = newSurnameStr
            name = newNameStr
            patronim = newPatronimStr
            birthdate = newBirthdateStr
            startStep3()
        }
    }

    private fun startStep3(){
        setContentView(R.layout.activity_register3)

        val btnLicense = findViewById<LinearLayout>(R.id.btn_pick_license)
        val btnPassport = findViewById<LinearLayout>(R.id.btn_pick_passport)
        val tvLicenseName = findViewById<TextView>(R.id.tv_license_name)
        val tvPassportName = findViewById<TextView>(R.id.tv_passport_name)

        if (licenseUri != null)
            tvLicenseName.text = getFileName(licenseUri!!)
        if (passportUri != null)
            tvPassportName.text = getFileName(passportUri!!)

        val newLicNum = findViewById<EditText>(R.id.fld_reg_licnum)
        val tilDate = findViewById<TextInputLayout>(R.id.til_license_date)
        val newLicDate = findViewById<TextInputEditText>(R.id.fld_reg_licdate)

        newLicNum.setText(licenseNumber)
        newLicDate.setText(licenseDate)

        findViewById<ImageView>(R.id.btn_avatar_plus).setOnClickListener {
            pickAvatarImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        tilDate.setStartIconOnClickListener {
            showDatePicker(newLicDate, "Выбор даты выдачи")
        }
        newLicDate.setOnClickListener {
            showDatePicker(newLicDate, "Выбор даты выдачи")
        }

        findViewById<TextView>(R.id.btn_reg3_back).setOnClickListener {
            startStep2()
        }

        btnLicense.setOnClickListener {
            pickLicenseImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }
        btnPassport.setOnClickListener {
            pickPassportImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        findViewById<Button>(R.id.btn_reg3_next).setOnClickListener {
            val numStr = newLicNum.text.toString().trim()
            val dateStr = newLicDate.text.toString().trim()

            if (numStr.length != 10) {
                Toast.makeText(
                    this,
                    "Номер ВУ должен содержать 10 символов",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            if (dateStr.isEmpty()) {
                Toast.makeText(
                    this,
                    "Выберите дату выдачи",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            if (licenseUri == null || passportUri == null) {
                Toast.makeText(
                    this,
                    "Загрузите все необходимые фото",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            licenseNumber = numStr
            licenseDate = dateStr
            startStep4()
        }
    }

    private fun startStep4(){
        setContentView(R.layout.activity_register4)

        getSharedPreferences("app", MODE_PRIVATE).edit {
            putString("access_token", "new_user_token")
        }

        findViewById<Button>(R.id.btn_reg4_next).setOnClickListener {
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }
    }
}