package com.example.noree.helloworld;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button; // Import for Button
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        TextView welcomeTextView = findViewById(R.id.welcomeTextView);
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        welcomeTextView.setText("Welcome, " + name + "!");

        Button signInButton = findViewById(R.id.signInButton); // Assuming you add a button with this ID
        signInButton.setOnClickListener(view -> {
            Intent signInIntent = new Intent(WelcomeActivity.this, SignInActivity.class);
            startActivity(signInIntent);
        });
    }
}