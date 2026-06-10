package com.example.campsitecommander

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

//ST10508029 Relebohile Thato Phalatsi
class MainActivity : AppCompatActivity() {

    // Parallel arrays to store data
    private val itemNames = ArrayList<String>()
    private val itemQuantities = ArrayList<Int>()
    private val itemCategories = ArrayList<String>()
    private val itemNotes = ArrayList<String>()

    private lateinit var summaryTextView: TextView

    private val addItemLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val data: Intent? = result.data
            val name = data?.getStringExtra("EXTRA_NAME") ?: ""
            val quantity = data?.getIntExtra("EXTRA_QUANTITY", 0) ?: 0
            val category = data?.getStringExtra("EXTRA_CATEGORY") ?: ""
            val notes = data?.getStringExtra("EXTRA_NOTES") ?: ""

            if (name.isNotEmpty()) {
                itemNames.add(name)
                itemQuantities.add(quantity)
                itemCategories.add(category)
                itemNotes.add(notes)
                updateSummary()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        summaryTextView = findViewById(R.id.summaryTextView)
        val addGearButton = findViewById<Button>(R.id.addGearButton)
        val viewDetailsButton = findViewById<Button>(R.id.viewDetailsButton)

        addGearButton.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }

        viewDetailsButton.setOnClickListener {
            val intent = Intent(this, DetailViewActivity::class.java)
            intent.putStringArrayListExtra("NAMES", itemNames)
            intent.putIntegerArrayListExtra("QUANTITIES", itemQuantities)
            intent.putStringArrayListExtra("CATEGORIES", itemCategories)
            intent.putStringArrayListExtra("NOTES", itemNotes)
            startActivity(intent)
        }

        updateSummary()
    }

    @SuppressLint("SetTextI18n")
    private fun updateSummary() {
        // Requirement: Use a loop to calculate total items packed
        var totalQuantity = 0
        for (q in itemQuantities) {
            totalQuantity += q
        }
        summaryTextView.text = "Total Items Packed: $totalQuantity"
    }
}
