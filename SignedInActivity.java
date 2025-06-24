package com.example.noree.helloworld;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class SignedInActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signed_in);

        TextView welcomeTextView = findViewById(R.id.signedInTextView);
        Button signOutButton = findViewById(R.id.signOutButton);

        // Retrieve the name from the intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        welcomeTextView.setText("Welcome, " + name + "!");

        signOutButton.setOnClickListener(view -> {
            // Navigate back to MainActivity
            Intent mainIntent = new Intent(SignedInActivity.this, MainActivity.class);
            mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // Clear activity stack
            startActivity(mainIntent);
        });

        RadioGroup priceRangeRadioGroup = findViewById(R.id.priceRangeRadioGroup);
        Button searchButton = findViewById(R.id.searchButton);

        searchButton.setOnClickListener(view -> {
            int selectedRadioButtonId = priceRangeRadioGroup.getCheckedRadioButtonId();
            RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
            String selectedPriceRange = selectedRadioButton.getText().toString();

            // Create the intent inside the OnClickListener
            Intent searchIntent = new Intent(SignedInActivity.this, SearchResultsActivity.class);
            searchIntent.putExtra("priceRange", selectedPriceRange);
            searchIntent.putExtra("name", name); // Pass the name
            startActivity(searchIntent);
        });
    }
}