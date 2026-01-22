package com.example.kalkulator

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtAngka1 = findViewById<EditText>(R.id.edtAngka1)
        val edtAngka2 = findViewById<EditText>(R.id.edtAngka2)
        val txtHasil = findViewById<TextView>(R.id.txtHasil)

        findViewById<Button>(R.id.btnTambah).setOnClickListener {
            hitung(edtAngka1, edtAngka2, txtHasil, "+")
        }

        findViewById<Button>(R.id.btnKurang).setOnClickListener {
            hitung(edtAngka1, edtAngka2, txtHasil, "-")
        }

        findViewById<Button>(R.id.btnKali).setOnClickListener {
            hitung(edtAngka1, edtAngka2, txtHasil, "*")
        }

        findViewById<Button>(R.id.btnBagi).setOnClickListener {
            hitung(edtAngka1, edtAngka2, txtHasil, "/")
        }
    }

    private fun hitung(
        a: EditText,
        b: EditText,
        hasil: TextView,
        operator: String
    ) {
        if (a.text.isEmpty() || b.text.isEmpty()) {
            hasil.text = "Masukkan kedua angka"
            return
        }

        val angka1 = a.text.toString().toDouble()
        val angka2 = b.text.toString().toDouble()

        val result = when (operator) {
            "+" -> angka1 + angka2
            "-" -> angka1 - angka2
            "*" -> angka1 * angka2
            "/" -> if (angka2 != 0.0) angka1 / angka2 else "Error"
            else -> 0
        }

        hasil.text = "Hasil: $result"
    }
}

