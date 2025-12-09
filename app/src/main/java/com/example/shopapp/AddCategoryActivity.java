package com.example.shopapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shopapp.database.CategoryDAO;
import com.example.shopapp.model.Category;

public class AddCategoryActivity extends AppCompatActivity {

    private EditText etCategoryName;
    private Button btnSaveCategory;
    private CategoryDAO categoryDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_category);

        etCategoryName = findViewById(R.id.etCategoryName);
        btnSaveCategory = findViewById(R.id.btnSaveCategory);

        categoryDAO = new CategoryDAO(this);

        btnSaveCategory.setOnClickListener(v -> {
            String name = etCategoryName.getText().toString().trim();
            if (!name.isEmpty()) {
                // Créer un objet Category avec valeurs par défaut
                Category category = new Category(
                        0,           // id auto
                        name,
                        null,        // parentId
                        0,           // orderIndex
                        null,        // imageUrl
                        "#FFFFFF",   // backgroundColorHex
                        false,       // isFeatured
                        true         // showOnNavigation
                );

                boolean success = categoryDAO.addCategory(category);
                if (success) {
                    Toast.makeText(this, "Catégorie ajoutée avec succès", Toast.LENGTH_SHORT).show();
                    finish(); // revenir à CategoryAdminActivity
                } else {
                    Toast.makeText(this, "Erreur : catégorie non ajoutée", Toast.LENGTH_SHORT).show();
                }
            } else {
                etCategoryName.setError("Le nom est requis");
            }
        });
    }
}
