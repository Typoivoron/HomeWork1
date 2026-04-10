package com.moderntech.ecommerce.models;

public record OrderItem(Product product, int quantity, double priceAtPurchase) {

    public double subtotal() {
        return priceAtPurchase * quantity;
    }

    @Override
    public String toString() {
        return String.format("| %-30s | %3d | %12.2f ₽ | %12.2f ₽ |",
                product.name(), quantity, priceAtPurchase, subtotal());
    }
}
