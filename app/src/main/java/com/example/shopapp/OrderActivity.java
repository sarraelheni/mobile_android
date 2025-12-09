package com.example.shopapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopapp.R;
import com.example.shopapp.model.Order;
import com.example.shopapp.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OrderActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private OrderAdapter adapter;
    private List<Order> orderList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        recyclerView = findViewById(R.id.ordersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Exemple de commandes
        orderList = new ArrayList<>();
        orderList.add(new Order(1, "Sarra Elhani",
                Arrays.asList(
                        new Product("T-shirt rouge", "Vetements", 25.0),
                        new Product("Rouge à lèvres", "Makeup", 15.0)),
                "En cours"));

        orderList.add(new Order(2, "Sarra Elhani",
                Arrays.asList(
                        new Product("Sac à main", "Accessoires", 60.0)),
                "Livrée"));

        adapter = new OrderAdapter(orderList);
        recyclerView.setAdapter(adapter);
    }
}
