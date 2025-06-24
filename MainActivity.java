package com.example.noree.helloworld;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast; // Add this import


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button signupButton = findViewById(R.id.signupButton);
        signupButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
        Button listCustomersButton = findViewById(R.id.listCustomersButton); // Add this line
        listCustomersButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, CustomerListActivity.class);
            startActivity(intent);
        });
        Button signInButton = findViewById(R.id.signInButton); // Add this line
        signInButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, SignInActivity.class);
            startActivity(intent);
        });
        Button addBookButton = findViewById(R.id.addBookButton); // Add this line
        addBookButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddBookActivity.class);
            startActivity(intent);
        });
        Button listBooksButton = findViewById(R.id.listBooksButton); // Add this line
        listBooksButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, BookListActivity.class);
            startActivity(intent);
        });
        Button allDataButton = findViewById(R.id.allDataButton);
        allDataButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AllDataActivity.class);
            startActivity(intent);
        });
        Button resetDataButton = findViewById(R.id.resetDataButton); // Make sure you have this button in your layout
        resetDataButton.setOnClickListener(view -> {
            resetAllData();
        });

    }
    private void resetAllData() {
        CustomerDatabaseHelper customerDbHelper = new CustomerDatabaseHelper(this);
        BookDatabaseHelper bookDbHelper = new BookDatabaseHelper(this);

        SQLiteDatabase customerDb = customerDbHelper.getWritableDatabase();
        SQLiteDatabase bookDb = bookDbHelper.getWritableDatabase();

        // --- Reset Customers table ---
        customerDb.execSQL("DELETE FROM Customers");
        // customerDb.execSQL("UPDATE SQLITE_SEQUENCE SET SEQ=0 WHERE NAME='Customers'"); // Remove this line

        // --- Reset Books table ---
        bookDb.execSQL("DELETE FROM Books");
        // bookDb.execSQL("UPDATE SQLITE_SEQUENCE SET SEQ=0 WHERE NAME='Books'"); // Remove this line

        // --- Reset Purchases table ---
        bookDb.execSQL("DELETE FROM Purchases");
        // bookDb.execSQL("UPDATE SQLITE_SEQUENCE SET SEQ=0 WHERE NAME='Purchases'"); // Remove this line

        Toast.makeText(this, "All data has been reset.", Toast.LENGTH_SHORT).show();
    }
}