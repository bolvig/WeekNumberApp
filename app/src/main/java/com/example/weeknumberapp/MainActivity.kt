package com.example.weeknumberapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        val instructionText = findViewById<TextView>(R.id.instructionText)
        instructionText.text = """
            For at bruge Ugenummer widget:
            
            1. Tryk og hold på hjemmeskærmen
            2. Vælg 'Widgets'
            3. Find 'Ugenummer' widget
            4. Træk den til din hjemmeskærm
            
            Widget'en opdaterer automatisk hver time og viser:
            • Ugenummer
            • Ugedag
            • Om det er lige eller ulige uge
            • Datoen
            
            Grøn baggrund = Lige uge
            Orange baggrund = Ulige uge
        """.trimIndent()
    }
}
