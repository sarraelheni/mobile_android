package com.example.shopapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.shopapp.model.Order;
import com.example.shopapp.model.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    private DatabaseHelper dbHelper;

    public OrderDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Ajouter une commande
    public long addOrder(Order order) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("userId", order.getCustomerName()); // Id ou nom du client selon ta table USERS
        values.put("orderDate", System.currentTimeMillis());
        values.put("totalAmount", order.getTotalPrice());
        values.put("status", order.getStatus());

        long orderId = db.insert(DatabaseHelper.TABLE_ORDERS, null, values);

        // Ajouter les produits dans ORDER_ITEMS
        for (Product p : order.getProducts()) {
            ContentValues itemValues = new ContentValues();
            itemValues.put("orderId", orderId);
            itemValues.put("productId", p.getName()); // à remplacer par productId si tu l'as dans la table PRODUCTS
            itemValues.put("quantity", 1); // tu peux adapter selon le nombre
            itemValues.put("unitPrice", p.getPrice());

            db.insert(DatabaseHelper.TABLE_ORDER_ITEMS, null, itemValues);
        }

        db.close();
        return orderId;
    }

    // Récupérer toutes les commandes
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(DatabaseHelper.TABLE_ORDERS,
                null, null, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String customerName = cursor.getString(cursor.getColumnIndexOrThrow("userId")); // ou récupérer nom réel
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));
                double total = cursor.getDouble(cursor.getColumnIndexOrThrow("totalAmount"));

                // Ici tu devrais récupérer les produits liés à cette commande depuis ORDER_ITEMS
                List<Product> products = getProductsByOrderId(id);

                Order order = new Order(id, customerName, products, status);
                orders.add(order);
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return orders;
    }

    // Récupérer les produits d'une commande
    private List<Product> getProductsByOrderId(int orderId) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(DatabaseHelper.TABLE_ORDER_ITEMS,
                null,
                "orderId=?",
                new String[]{String.valueOf(orderId)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                // Ici il faut récupérer le produit depuis la table PRODUCTS
                String productId = cursor.getString(cursor.getColumnIndexOrThrow("productId"));

                // Exemple simplifié : tu peux créer un ProductDAO pour récupérer le produit complet
                products.add(new Product(productId, "", cursor.getDouble(cursor.getColumnIndexOrThrow("unitPrice"))));
            } while (cursor.moveToNext());
            cursor.close();
        }

        db.close();
        return products;
    }
}
