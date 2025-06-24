package com.example.noree.helloworld;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        EditText nameEditText = findViewById(R.id.signInNameEditText);
        Button submitButton = findViewById(R.id.signInSubmitButton);

        submitButton.setOnClickListener(view -> {
            String name = nameEditText.getText().toString();

            // --- Check if the name exists in the database ---
            CustomerDatabaseHelper dbHelper = new CustomerDatabaseHelper(this);
            boolean userExists = dbHelper.checkCustomerExists(name);

            if (userExists) {
                // Success: Move to SignedInActivity
                Intent intent = new Intent(SignInActivity.this, SignedInActivity.class);
                intent.putExtra("name", name);
                startActivity(intent);
            } else {
                // Error: User not found
                Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}