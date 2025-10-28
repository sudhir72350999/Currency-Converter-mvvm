package com.example.currencyconverterapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.currencyconverterapp.viewmodel.CurrencyViewModel
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: CurrencyViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this).get(CurrencyViewModel::class.java)

        val from  = findViewById<TextView>(R.id.from)
        val to = findViewById<TextView>(R.id.to)
        val resulText = findViewById<TextView>(R.id.resulttext)
        val btn = findViewById<TextView>(R.id.convertbtn)

        btn.setOnClickListener {
            viewModel.convert(from.text.toString(),to.text.toString())
        }

        viewModel.result.observe(this){
            resulText.text = "${from.text} = ${to.text}"


        }
    }
}