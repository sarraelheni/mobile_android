package com.example.shopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.shopapp.R;

public class CustomerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer);

        // Exemple : bouton pour voir les catégories
        Button btnViewCategories = findViewById(R.id.btnViewCategories);
        btnViewCategories.setOnClickListener(v -> {
            startActivity(new Intent(CustomerActivity.this, CategoryActivity.class));
        });
    }
}
