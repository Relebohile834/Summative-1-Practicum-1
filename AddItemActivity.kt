package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

//ST10508029 Relebohile Thato Phalatsi
class AddItemActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val quantityEditText = findViewById<EditText>(R.id.quantityEditText)
        val categorySpinner = findViewById<Spinner>(R.id.categorySpinner)
        val notesEditText = findViewById<EditText>(R.id.notesEditText)
        val saveButton = findViewById<Button>(R.id.saveButton)

        // Predefined categories
        val categories = arrayOf("Shelter", "Cooking", "First Aid", "Food Supplies", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = adapter

        // Save button
        //This saves the data the user enters in the fields to the MainActivity
        saveButton.setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val quantityStr = quantityEditText.text.toString().trim()
            val category = categorySpinner.selectedItem.toString().trim()
            val notes = notesEditText.text.toString().trim()

            // Input Validation
            //Error Handling
            //The app handles input errors by providing constructive feedback if the user takes incorrect action.
            //The following IF statements cause the user to ensure that they enter a name, quantity, and also ensure that the quantity is a number and not a word.
            if (name.isEmpty()) {
                nameEditText.error = "Please enter an item name"
                return@setOnClickListener
            }

            if (quantityStr.isEmpty()) {
                quantityEditText.error = "Please enter a quantity"
                return@setOnClickListener
            }

            val quantity = quantityStr.toIntOrNull()
            if (quantity == null || quantity <= 0) {
                quantityEditText.error = "Enter a valid quantity (> 0)"
                return@setOnClickListener
            }

            // Return data to MainActivity
            val resultIntent = Intent()
            resultIntent.putExtra("EXTRA_NAME", name)
            resultIntent.putExtra("EXTRA_QUANTITY", quantity)
            resultIntent.putExtra("EXTRA_CATEGORY", category)
            resultIntent.putExtra("EXTRA_NOTES", notes)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
