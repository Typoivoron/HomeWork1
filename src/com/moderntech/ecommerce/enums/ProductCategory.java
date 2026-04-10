package com.moderntech.ecommerce.enums;

public enum ProductCategory {
    SMARTPHONE("Смартфон"),
    LAPTOP("Ноутбук"),
    TABLET("Планшет"),
    ACCESSORY("Аксессуар"),
    CAMERA("Камера");

    private final String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
