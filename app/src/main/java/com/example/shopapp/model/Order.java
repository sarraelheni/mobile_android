package com.example.shopapp.model;

import java.util.List;

public class Order {

    private int id;
    private String customerName; // ou customerId si tu veux plus tard
    private List<Product> products;
    private double totalPrice;

    // Statut de la commande (ex: "En cours", "Livrée")
    private String status;

    public Order(int id, String customerName, List<Product> products, String status) {
        this.id = id;
        this.customerName = customerName;
        this.products = products;
        this.status = status;
        this.totalPrice = calculateTotal();
    }

    // Calculer le total automatiquement
    private double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) {
        this.products = products;
        this.totalPrice = calculateTotal();
    }

    public double getTotalPrice() { return totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
