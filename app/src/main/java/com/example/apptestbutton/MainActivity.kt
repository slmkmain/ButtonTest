package com.example.apptestbutton

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var isRed = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.colorButton)
        button.setOnClickListener{
            if(isRed){
                button.text = "Красный"
                button.setBackgroundColor(Color.RED)
            }
            else{
                button.text = "синий"
                button.setBackgroundColor(Color.BLUE)
            }
            isRed = !isRed
        }
    }
}