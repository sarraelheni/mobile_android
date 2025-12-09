package com.example.shopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopapp.model.Order;
import com.example.shopapp.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OrderAdminActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private Button btnLogoutOrdersAdmin;
    private List<Order> orderList;
    private OrderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_admin);

        recyclerViewOrders = findViewById(R.id.recyclerViewOrders);
        btnLogoutOrdersAdmin = findViewById(R.id.btnLogoutOrdersAdmin);

        // Initialiser les commandes fictives
        initOrders();

        // Configurer RecyclerView
        adapter = new OrderAdapter(orderList);
        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewOrders.setAdapter(adapter);

        // Déconnexion
        btnLogoutOrdersAdmin.setOnClickListener(v -> {
            startActivity(new Intent(OrderAdminActivity.this, AdminActivity.class));
            finish();
        });
    }

    private void initOrders() {
        orderList = new ArrayList<>();

        // Exemple de produits
        Product p1 = new Product("T-shirt","Vetements", 24.99);
        Product p2 = new Product("Casquette", "Accessoires", 12.99 );
        Product p3 = new Product("Rouge à lèvres", "Makeup", 9.99);

        orderList.add(new Order(1, "Sarra Elhani", Arrays.asList(p1, p2), "En cours"));
        orderList.add(new Order(2, "Alice Martin", Arrays.asList(p3), "Livrée"));
        orderList.add(new Order(3, "Bob Dupont", Arrays.asList(p1, p3), "En cours"));
    }

    // --- Adapter interne pour RecyclerView ---
    private static class OrderAdapter extends RecyclerView.Adapter<OrderViewHolder> {

        private final List<Order> orders;

        public OrderAdapter(List<Order> orders) {
            this.orders = orders;
        }

        @Override
        public OrderViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View view = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
            return new OrderViewHolder(view);
        }

        @Override
        public void onBindViewHolder(OrderViewHolder holder, int position) {
            Order order = orders.get(position);
            holder.bind(order);
        }

        @Override
        public int getItemCount() {
            return orders.size();
        }
    }

    // --- ViewHolder interne ---
    private static class OrderViewHolder extends RecyclerView.ViewHolder {

        private final android.widget.TextView text1;
        private final android.widget.TextView text2;

        public OrderViewHolder(android.view.View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }

        public void bind(Order order) {
            text1.setText("Commande #" + order.getId() + " - Client: " + order.getCustomerName());

            // Construire la liste des produits et total
            StringBuilder sb = new StringBuilder();
            for (Product p : order.getProducts()) {
                sb.append(p.getName()).append(" ($").append(p.getPrice()).append("), ");
            }
            // Retirer la dernière virgule
            if (sb.length() > 2) sb.setLength(sb.length() - 2);

            text2.setText("Produits: " + sb.toString() + " | Total: $" + order.getTotalPrice() + " | Statut: " + order.getStatus());
        }
    }
}
