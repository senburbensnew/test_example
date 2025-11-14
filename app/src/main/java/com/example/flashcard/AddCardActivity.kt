package com.example.flashcard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class AddCardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_card)

        val cancelButton = findViewById<ImageButton>(R.id.btn_cancel)
        val questionEditText = findViewById<EditText>(R.id.edit_question)
        val answerEditText = findViewById<EditText>(R.id.edit_answer)
        val saveButton = findViewById<ImageButton>(R.id.btn_save)

        cancelButton.setOnClickListener {
            finish()
        }

        saveButton.setOnClickListener {
            val question = questionEditText.text.toString()
            val answer = answerEditText.text.toString()

            val resultIntent = Intent()
            resultIntent.putExtra("question", question)
            resultIntent.putExtra("answer", answer)

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
