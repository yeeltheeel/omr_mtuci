package com.example.mobileproject.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.CustomCredential
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.util.Log
import android.util.Patterns
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.credentials.GetCredentialResponse
import com.example.mobileproject.R
import com.example.mobileproject.main.MainActivity

class LoginActivity : AppCompatActivity() {
    private var email = ""
    private var password = ""
    private val WEB_CLIENT_ID = "421968652316-5bmsvpi1678mt0fk5f0np396hd53iepe.apps.googleusercontent.com"
    private lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        credentialManager = CredentialManager.create(this)

        findViewById<Button>(R.id.btn_login_normal).setOnClickListener {
            val emailStr = findViewById<EditText>(R.id.fld_login_email).text.toString().trim()
            val pass = findViewById<EditText>(R.id.fld_login_pass).text.toString()

            if (emailStr.isEmpty() || pass.isEmpty()) {
                Toast.makeText(
                    this,
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                Toast.makeText(
                    this,
                    "Введите корректный адрес электронной почты",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            email = emailStr
            password = pass
            val correctCreds = true

            if (!correctCreds){
                Toast.makeText(
                    this,
                    "Неверные почта или пароль",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            getSharedPreferences("app", MODE_PRIVATE).edit {
                putString("access_token", "new_user_token")
            }

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        findViewById<LinearLayout>(R.id.btn_login_google).setOnClickListener {
            signInWithGoogle()
        }

        findViewById<TextView>(R.id.btn_register).setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
            finish()
        }
    }

    private fun signInWithGoogle() {
        val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(WEB_CLIENT_ID)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(signInWithGoogleOption)
            .build()

        CoroutineScope(Dispatchers.Main).launch {
            try {
                val result = credentialManager.getCredential(
                    context = this@LoginActivity,
                    request = request
                )
                handleSignInResult(result)
            } catch (e: GetCredentialException) {
                Log.e("GoogleLogin", "Error: ${e.message}", e)
                Toast.makeText(
                    this@LoginActivity,
                    "Ошибка входа через Google",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun handleSignInResult(result: GetCredentialResponse) {
        val credential = result.credential

        if (credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            try {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                val idToken = googleIdTokenCredential.idToken

                Log.d("GoogleLogin", "ID Token: $idToken")

                getSharedPreferences("app", MODE_PRIVATE).edit {
                        putString("access_token", idToken)
                    }

                startActivity(Intent(this, MainActivity::class.java))
                finishAffinity()

            } catch (e: GoogleIdTokenParsingException) {
                Log.e("GoogleLogin", "Invalid token: ${e.message}", e)
            }
        } else {
            Log.w("GoogleLogin", "Unexpected credential type")
        }
    }
}
