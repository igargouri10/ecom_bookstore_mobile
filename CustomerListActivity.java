package com.example.noree.helloworld;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CustomerListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_list);

        LinearLayout customerListLayout = findViewById(R.id.customerListLayout);
        CustomerDatabaseHelper dbHelper = new CustomerDatabaseHelper(this);
        Cursor cursor = dbHelper.getAllCustomers();

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));

                TextView customerTextView = new TextView(this);
                customerTextView.setText(name);
                customerTextView.setClickable(true);
                customerTextView.setOnClickListener(view -> {
                    Intent intent = new Intent(CustomerListActivity.this, CustomerDetailsActivity.class);
                    intent.putExtra("customerId", id);
                    startActivity(intent);
                });
                customerListLayout.addView(customerTextView);

            } while (cursor.moveToNext());
        } else {
            TextView noCustomersTextView = new TextView(this);
            noCustomersTextView.setText("No customers found.");
            customerListLayout.addView(noCustomersTextView);
        }
        cursor.close();
    }
}