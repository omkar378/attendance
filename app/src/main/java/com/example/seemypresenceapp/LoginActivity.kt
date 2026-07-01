package com.example.seemypresenceapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val formContainer = findViewById<ConstraintLayout>(R.id.formContainer)
        val btnAdminSelect = findViewById<Button>(R.id.btnAdminSelect)
        val btnStudentSelect = findViewById<Button>(R.id.btnStudentSelect)
        val txtTitle = findViewById<TextView>(R.id.txtTitle)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val tvNameLabel = findViewById<TextView>(R.id.tvNameLabel)
        val tvPasswordLabel = findViewById<TextView>(R.id.tvPasswordLabel)
        val txtSubtitle = findViewById<TextView>(R.id.txtSubtitle)
        val txtForgot = findViewById<TextView>(R.id.txtForgot)
        val txtRegister = findViewById<TextView>(R.id.txtRegister)

        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }

        btnAdminSelect.setOnClickListener {
            // Admin UI (White Theme)
            formContainer.setBackgroundResource(R.drawable.bg_login_card)
            txtTitle.setText(R.string.admin_login)
            txtTitle.setTextColor(Color.BLACK)
            txtSubtitle.setTextColor(Color.parseColor("#9E9E9E"))
            tvNameLabel.setTextColor(Color.parseColor("#9E9E9E"))
            tvPasswordLabel.setTextColor(Color.parseColor("#9E9E9E"))
            
            etEmail.setTextColor(Color.BLACK)
            etEmail.setHintTextColor(Color.parseColor("#757575"))
            etEmail.setBackgroundResource(R.drawable.bg_edittext)
            
            etPassword.setTextColor(Color.BLACK)
            etPassword.setHintTextColor(Color.parseColor("#757575"))
            etPassword.setBackgroundResource(R.drawable.bg_edittext)
            
            txtForgot.setTextColor(Color.parseColor("#9E9E9E"))
            txtRegister.setTextColor(Color.parseColor("#9E9E9E"))

            // Button selection styling
            btnAdminSelect.setBackgroundResource(R.drawable.bg_button)
            btnAdminSelect.setTextColor(Color.WHITE)
            btnStudentSelect.setBackgroundResource(R.drawable.bg_edittext)
            btnStudentSelect.setTextColor(Color.BLACK)
        }

        btnStudentSelect.setOnClickListener {
            // Student UI (Dark Theme)
            formContainer.setBackgroundResource(R.drawable.bg_login_card_dark)
            txtTitle.setText(R.string.student_login)
            txtTitle.setTextColor(Color.WHITE)
            txtSubtitle.setTextColor(Color.parseColor("#94A3B8"))
            tvNameLabel.setTextColor(Color.parseColor("#94A3B8"))
            tvPasswordLabel.setTextColor(Color.parseColor("#94A3B8"))

            etEmail.setTextColor(Color.WHITE)
            etEmail.setHintTextColor(Color.parseColor("#94A3B8"))
            etEmail.setBackgroundResource(R.drawable.bg_edittext_dark)

            etPassword.setTextColor(Color.WHITE)
            etPassword.setHintTextColor(Color.parseColor("#94A3B8"))
            etPassword.setBackgroundResource(R.drawable.bg_edittext_dark)

            txtForgot.setTextColor(Color.parseColor("#94A3B8"))
            txtRegister.setTextColor(Color.parseColor("#94A3B8"))

            // Button selection styling
            btnStudentSelect.setBackgroundResource(R.drawable.bg_button)
            btnStudentSelect.setTextColor(Color.WHITE)
            btnAdminSelect.setBackgroundResource(R.drawable.bg_edittext)
            btnAdminSelect.setTextColor(Color.BLACK)
        }
    }
}
