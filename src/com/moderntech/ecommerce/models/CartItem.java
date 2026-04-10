package com.moderntech.ecommerce.models;

public record CartItem(Product product, int quantity) {

    public double subtotal() {
        return product.price() * quantity;
    }

    @Override
    public String toString() {
        return String.format("| %-30s | %3d | %12.2f ₽ |", product.name(), quantity, subtotal());
    }
}
