package com.example.shopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.shopapp.ProductActivity;
import com.example.shopapp.R;

public class CategoryActivity extends AppCompatActivity {

    private Button btnVetements, btnAccessoires, btnMakeup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        // Récupération des boutons
        btnVetements = findViewById(R.id.btnVetements);
        btnAccessoires = findViewById(R.id.btnAccessoires);
        btnMakeup = findViewById(R.id.btnMakeup);

        // Gestion des clics
        btnVetements.setOnClickListener(v -> openProducts("Vetements"));
        btnAccessoires.setOnClickListener(v -> openProducts("Accessoires"));
        btnMakeup.setOnClickListener(v -> openProducts("Makeup"));
    }

    // Fonction pour ouvrir ProductActivity avec le nom de la catégorie
    private void openProducts(String categoryName) {
        Intent intent = new Intent(CategoryActivity.this, ProductActivity.class);
        intent.putExtra("categoryName", categoryName);
        startActivity(intent);
    }
}
