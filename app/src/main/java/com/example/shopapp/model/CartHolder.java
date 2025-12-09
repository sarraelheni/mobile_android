package com.example.shopapp.model;

public class CartHolder {
    private static Cart cart;

    public static void setCart(Cart c) { cart = c; }
    public static Cart getCart() { return cart; }
}
