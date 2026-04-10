package com.moderntech.ecommerce.enums;

public enum OrderStatus {
    PENDING("Ожидает"),
    CONFIRMED("Подтверждён"),
    PROCESSING("В обработке"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменён");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
