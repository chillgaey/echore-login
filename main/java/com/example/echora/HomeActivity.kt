package com.example.echora

import android.os.Bundle
import androidx.activity.ComponentActivity
import android.widget.TextView
import android.view.Gravity
import android.widget.LinearLayout

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER

        val text = TextView(this)
        text.text = "Welcome to ECHORA Home"
        text.textSize = 22f

        layout.addView(text)

        setContentView(layout)
    }
}