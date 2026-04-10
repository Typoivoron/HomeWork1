package com.moderntech.ecommerce.models;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private static final double VAT_RATE = 0.20;

    private final List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).product().id().equals(product.id())) {
                int newQty = items.get(i).quantity() + quantity;
                items.set(i, new CartItem(product, newQty));
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public void removeItem(String productId) {
        items.removeIf(item -> item.product().id().equals(productId));
    }

    public double getSubtotal() {
        return items.stream().mapToDouble(CartItem::subtotal).sum();
    }

    public double getVat() {
        return getSubtotal() * VAT_RATE;
    }

    public double getTotal() {
        return getSubtotal() + getVat();
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }

    public void display() {
        System.out.println("\n===== КОРЗИНА =====");
        System.out.printf("| %-30s | %3s | %14s |%n", "Товар", "Кол", "Подытог");
        System.out.println("|" + "-".repeat(32) + "|" + "-".repeat(5) + "|" + "-".repeat(16) + "|");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("|" + "-".repeat(32) + "|" + "-".repeat(5) + "|" + "-".repeat(16) + "|");
        System.out.printf("  Подытог без НДС: %12.2f ₽%n", getSubtotal());
        System.out.printf("  НДС (20%%):       %12.2f ₽%n", getVat());
        System.out.printf("  ИТОГО:           %12.2f ₽%n", getTotal());
    }
}
