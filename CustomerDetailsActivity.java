package com.example.noree.helloworld;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CustomerDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_details);

        TextView nameTextView = findViewById(R.id.nameTextView);
        TextView booksPurchasedTextView = findViewById(R.id.booksPurchasedTextView);
        TextView amountSpentTextView = findViewById(R.id.amountSpentTextView);

        Intent intent = getIntent();
        int customerId = intent.getIntExtra("customerId", -1);

        if (customerId != -1) {
            CustomerDatabaseHelper dbHelper = new CustomerDatabaseHelper(this);
            Cursor cursor = dbHelper.getCustomer(customerId);

            if (cursor.moveToFirst()) {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                int booksPurchased = cursor.getInt(cursor.getColumnIndexOrThrow("books_purchased"));
                double amountSpent = cursor.getDouble(cursor.getColumnIndexOrThrow("amount_spent"));

                nameTextView.setText("Name: " + name);
                booksPurchasedTextView.setText("Books Purchased: " + booksPurchased);
                amountSpentTextView.setText("Amount Spent: $" + amountSpent);
            }
            cursor.close();
        }
    }
}