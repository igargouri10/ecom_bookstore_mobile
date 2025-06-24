package com.example.noree.helloworld;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddBookActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        EditText isbnEditText = findViewById(R.id.isbnEditText);
        EditText titleEditText = findViewById(R.id.titleEditText);
        EditText priceEditText = findViewById(R.id.priceEditText);
        Button createBookButton = findViewById(R.id.createBookButton);

        createBookButton.setOnClickListener(view -> {
            String isbn = isbnEditText.getText().toString();
            String title = titleEditText.getText().toString();
            String priceString = priceEditText.getText().toString();

            // --- Validation ---
            if (isbn.length() != 10) {
                Toast.makeText(this, "ISBN must be 10 characters", Toast.LENGTH_SHORT).show();
                return;
            }
            if (title.isEmpty()) {
                Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            if (priceString.isEmpty()) {
                Toast.makeText(this, "Price cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            double price = Double.parseDouble(priceString);

            // --- Insert book into database ---
            BookDatabaseHelper dbHelper = new BookDatabaseHelper(this);
            long newRowId = dbHelper.insertBook(isbn, title, price);

            if (newRowId != -1) {
                Toast.makeText(this, "Book added successfully", Toast.LENGTH_SHORT).show();
                // Navigate back to MainActivity
                Intent intent = new Intent(AddBookActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Error adding book", Toast.LENGTH_SHORT).show();
            }
        });
    }
}