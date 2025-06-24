package com.example.noree.helloworld;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        TextView bookDetailsTextView = findViewById(R.id.bookDetailsTextView);
        Button purchaseButton = findViewById(R.id.purchaseButton);

        Intent intent = getIntent();
        String isbn = intent.getStringExtra("isbn");
        String customerName = intent.getStringExtra("name");

        BookDatabaseHelper dbHelper = new BookDatabaseHelper(this);
        Cursor cursor = dbHelper.getBookDetails(isbn);

        if (cursor.moveToFirst()) {
            String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
            double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));

            String details = "Title: " + title + "\n" +
                    "Price: $" + price + "\n";
            bookDetailsTextView.setText(details);

            purchaseButton.setOnClickListener(view -> {
                CustomerDatabaseHelper customerDbHelper = new CustomerDatabaseHelper(this);

                if (!dbHelper.isBookPurchased(isbn, customerName)) {
                    customerDbHelper.updateCustomerPurchase(customerName, price);
                    dbHelper.updateBookPurchasedBy(isbn, customerName);

                    dbHelper.recordPurchase(isbn, customerName, title, price);

                    Toast.makeText(this, "Book purchased successfully!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "You have already purchased this book.", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            bookDetailsTextView.setText("Book not found.");
        }
        cursor.close();
    }
}