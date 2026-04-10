package com.moderntech.ecommerce.models;

import com.moderntech.ecommerce.enums.ProductCategory;

public record Product(String id, String name, ProductCategory category, double price, int stock) {

    @Override
    public String toString() {
        return String.format("| %-6s | %-30s | %-12s | %10.2f ₽ | %5d шт. |",
                id, name, category.getDisplayName(), price, stock);
    }
}
