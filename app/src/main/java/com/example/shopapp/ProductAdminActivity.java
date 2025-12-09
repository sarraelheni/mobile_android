package com.example.shopapp;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.shopapp.R;

public class ProductAdminActivity extends AppCompatActivity {

    private Button btnAddProduct, btnEditProduct, btnDeleteProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_admin);

        btnAddProduct = findViewById(R.id.btnAddProduct);
        btnEditProduct = findViewById(R.id.btnEditProduct);
        btnDeleteProduct = findViewById(R.id.btnDeleteProduct);

        btnAddProduct.setOnClickListener(v -> {
            // ouvrir formulaire ajout produit
        });

        btnEditProduct.setOnClickListener(v -> {
            // formulaire modification produit
        });

        btnDeleteProduct.setOnClickListener(v -> {
            // supprimer produit
        });
    }
}
