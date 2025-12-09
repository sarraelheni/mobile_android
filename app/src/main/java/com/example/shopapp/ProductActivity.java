package com.example.shopapp;
import static androidx.core.content.ContextCompat.startActivity;

import com.example.shopapp.CartActivity;
import com.example.shopapp.ProductAdapter;
import com.example.shopapp.R;
import com.example.shopapp.model.Cart;
import com.example.shopapp.model.CartHolder;
import com.example.shopapp.model.Product;
import android.widget.TextView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ProductActivity extends AppCompatActivity {

    private TextView categoryTitle;
    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> allProducts;
    private List<Product> filteredProducts;

    private Button btnViewCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        categoryTitle = findViewById(R.id.categoryTitle);
        recyclerView = findViewById(R.id.productRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        btnViewCart = findViewById(R.id.btnViewCart);

        // Tous les produits
        allProducts = new ArrayList<>();
        allProducts.add(new Product("T-shirt rouge", "Vetements", 25.0));
        allProducts.add(new Product("Jean bleu", "Vetements", 45.0));
        allProducts.add(new Product("Sac à main", "Accessoires", 60.0));
        allProducts.add(new Product("Montre", "Accessoires", 120.0));
        allProducts.add(new Product("Rouge à lèvres", "Makeup", 15.0));
        allProducts.add(new Product("Fond de teint", "Makeup", 35.0));

        String categoryName = getIntent().getStringExtra("categoryName");
        if (categoryName != null) {
            categoryTitle.setText("Produits : " + categoryName);

            filteredProducts = new ArrayList<>();
            for (Product p : allProducts) {
                if (p.getCategory().equals(categoryName)) {
                    filteredProducts.add(p);
                }
            }

            adapter = new ProductAdapter(filteredProducts);
            recyclerView.setAdapter(adapter);
        }

        btnViewCart.setOnClickListener(v -> {
            startActivity(new Intent(ProductActivity.this, CartActivity.class));
        });
    }
}

