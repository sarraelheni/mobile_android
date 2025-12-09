package com.example.shopapp;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class CategoryAdminActivity extends AppCompatActivity {

    private Button btnAddCategory, btnEditCategory, btnDeleteCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_admin);

        btnAddCategory = findViewById(R.id.btnAddCategory);
        btnEditCategory = findViewById(R.id.btnEditCategory);
        btnDeleteCategory = findViewById(R.id.btnDeleteCategory);

        // Exemple de click
        btnAddCategory.setOnClickListener(v -> {
            // ouvrir un formulaire pour ajouter une catégorie
        });

        btnEditCategory.setOnClickListener(v -> {
            // ouvrir un formulaire ou liste pour modifier une catégorie
        });

        btnDeleteCategory.setOnClickListener(v -> {
            // supprimer une catégorie
        });
    }
}
