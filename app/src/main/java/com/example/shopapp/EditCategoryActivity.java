package com.example.shopapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.shopapp.database.CategoryDAO;
import com.example.shopapp.model.Category;

public class EditCategoryActivity extends AppCompatActivity {

    private EditText etCategoryName;
    private Button btnUpdateCategory;
    private CategoryDAO categoryDAO;
    private Category category; // catégorie à modifier

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_category);

        etCategoryName = findViewById(R.id.etCategoryName);
        btnUpdateCategory = findViewById(R.id.btnUpdateCategory);
        categoryDAO = new CategoryDAO(this);

        // Récupérer la catégorie passée depuis CategoryAdminActivity
        int categoryId = getIntent().getIntExtra("categoryId", -1);
        if (categoryId == -1) {
            Toast.makeText(this, "Erreur : catégorie non trouvée", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Charger la catégorie depuis la DB
        category = categoryDAO.getCategoryById(categoryId);
        if (category == null) {
            Toast.makeText(this, "Catégorie introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Pré-remplir le formulaire
        etCategoryName.setText(category.getName());

        btnUpdateCategory.setOnClickListener(v -> {
            String newName = etCategoryName.getText().toString().trim();
            if (!newName.isEmpty()) {
                category.setName(newName); // mettre à jour le nom
                boolean success = categoryDAO.updateCategory(category);
                if (success) {
                    Toast.makeText(this, "Catégorie mise à jour", Toast.LENGTH_SHORT).show();
                    finish(); // revenir à CategoryAdminActivity
                } else {
                    Toast.makeText(this, "Erreur lors de la mise à jour", Toast.LENGTH_SHORT).show();
                }
            } else {
                etCategoryName.setError("Le nom est requis");
            }
        });

    }
}
