package com.example.noree.helloworld;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SearchResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_results);

        LinearLayout searchResultsLayout = findViewById(R.id.searchResultsLayout);
        Intent intent = getIntent();
        String priceRange = intent.getStringExtra("priceRange");

        BookDatabaseHelper dbHelper = new BookDatabaseHelper(this);
        Cursor cursor = dbHelper.getBooksByPriceRange(priceRange);

        if (cursor.moveToFirst()) {
            do {
                String isbn = cursor.getString(cursor.getColumnIndexOrThrow("isbn"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));

                TextView bookTextView = new TextView(this);
                bookTextView.setText(title);
                bookTextView.setClickable(true);
                bookTextView.setOnClickListener(view -> {
                    Intent bookDetailsIntent = new Intent(SearchResultsActivity.this, BookDetailsActivity.class);
                    bookDetailsIntent.putExtra("isbn", isbn);
                    // Pass the customer's name to BookDetailsActivity
                    bookDetailsIntent.putExtra("name", intent.getStringExtra("name"));
                    startActivity(bookDetailsIntent);
                });
                searchResultsLayout.addView(bookTextView);

            } while (cursor.moveToNext());
        } else {
            TextView noBooksTextView = new TextView(this);
            noBooksTextView.setText("No books found in this price range.");
            searchResultsLayout.addView(noBooksTextView);
        }
        cursor.close();
    }
}