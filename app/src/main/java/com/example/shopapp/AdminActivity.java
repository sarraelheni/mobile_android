package com.example.shopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shopapp.CategoryActivity;
import com.example.shopapp.ProductActivity;
import com.example.shopapp.UserActivity;
import com.example.shopapp.OrderActivity;

public class AdminActivity extends AppCompatActivity {

    private Button btnManageCategories, btnManageProducts, btnManageUsers, btnViewOrders, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Récupération des boutons
        btnManageCategories = findViewById(R.id.btnManageCategories);
        btnManageProducts = findViewById(R.id.btnManageProducts);
        btnManageUsers = findViewById(R.id.btnManageUsers);
        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnLogout = findViewById(R.id.btnLogout);

        // Gérer les clics
        btnManageCategories.setOnClickListener(v ->
                startActivity(new Intent(AdminActivity.this, CategoryAdminActivity.class))
        );

        btnManageProducts.setOnClickListener(v ->
                startActivity(new Intent(AdminActivity.this, ProductAdminActivity.class))
        );

        btnManageUsers.setOnClickListener(v ->
                startActivity(new Intent(AdminActivity.this, UserActivity.class))
        );

        btnViewOrders.setOnClickListener(v ->
                startActivity(new Intent(AdminActivity.this, OrderAdminActivity.class))
        );

        btnLogout.setOnClickListener(v -> finish()); // Fermer l'adminActivity pour simuler logout
    }
}
