package com.example.noree.helloworld;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_list);

        LinearLayout bookListLayout = findViewById(R.id.bookListLayout);
        BookDatabaseHelper dbHelper = new BookDatabaseHelper(this);
        Cursor cursor = dbHelper.getAllBooks();

        if (cursor.moveToFirst()) {
            do {
                String isbn = cursor.getString(cursor.getColumnIndexOrThrow("isbn"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));

                TextView bookTextView = new TextView(this);
                bookTextView.setText(title);
                bookTextView.setClickable(true);
                bookTextView.setOnClickListener(view -> {
                    Intent intent = new Intent(BookListActivity.this, BookDetailsActivity.class);
                    intent.putExtra("isbn", isbn);
                    startActivity(intent);
                });
                bookListLayout.addView(bookTextView);

            } while (cursor.moveToNext());
        } else {
            TextView noBooksTextView = new TextView(this);
            noBooksTextView.setText("No books found.");
            bookListLayout.addView(noBooksTextView);
        }
        cursor.close();
    }
}