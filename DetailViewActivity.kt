package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

//ST10508029 Relebohile Thato Phalatsi
class DetailViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_view)

        val detailContentTextView = findViewById<TextView>(R.id.detailContentTextView)
        val backToBaseButton = findViewById<Button>(R.id.backToBaseButton)
        backToBaseButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Retrieve data from Intent
        val names = intent.getStringArrayListExtra("NAMES") ?: arrayListOf()
        val quantities = intent.getIntegerArrayListExtra("QUANTITIES") ?: arrayListOf()
        val categories = intent.getStringArrayListExtra("CATEGORIES") ?: arrayListOf()
        val notes = intent.getStringArrayListExtra("NOTES") ?: arrayListOf()

        if (names.isNotEmpty()) {
            val displayBuilder = StringBuilder()
            
            // Requirement: Use a loop to display the full list of gear with details
            for (i in 0 until names.size) {
                displayBuilder.append("ITEM: ${names[i]}\n")
                displayBuilder.append("CATEGORY: ${categories[i]}\n")
                displayBuilder.append("QUANTITY: ${quantities[i]}\n")
                displayBuilder.append("NOTES: ${notes[i].ifEmpty { "N/A" }}\n")
                displayBuilder.append("-----------------------------\n\n")
            }
            detailContentTextView.text = displayBuilder.toString()
        }
    }
}
