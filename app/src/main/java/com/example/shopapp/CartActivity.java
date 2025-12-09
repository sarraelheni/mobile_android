package com.example.shopapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shopapp.database.OrderDAO;
import com.example.shopapp.model.Cart;
import com.example.shopapp.model.CartHolder;
import com.example.shopapp.model.Order;
import com.example.shopapp.model.Product;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView totalText;
    private Button btnPlaceOrder;

    private Cart cart;
    private CartAdapter adapter;
    private OrderDAO orderDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cartRecyclerView);
        totalText = findViewById(R.id.totalText);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        cart = CartHolder.getCart();
        if (cart == null) cart = Cart.getInstance();


        orderDAO = new OrderDAO(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(cart.getProducts(), product -> {
            cart.removeProduct(product);
            adapter.notifyDataSetChanged();
            updateTotal();
        });
        recyclerView.setAdapter(adapter);

        updateTotal();

        btnPlaceOrder.setOnClickListener(v -> {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Le panier est vide !", Toast.LENGTH_SHORT).show();
            } else {
                // Crée la commande et enregistre en DB
                Order order = new Order(0, "NomClient", cart.getProducts(), "En cours");
                orderDAO.addOrder(order);

                Toast.makeText(this, "Commande passée ! Total : " + order.getTotalPrice() + "€", Toast.LENGTH_SHORT).show();

                cart.clear();
                adapter.notifyDataSetChanged();
                updateTotal();
            }
        });
    }

    private void updateTotal() {
        totalText.setText("Total : " + cart.getTotalPrice() + "€");
    }
}

