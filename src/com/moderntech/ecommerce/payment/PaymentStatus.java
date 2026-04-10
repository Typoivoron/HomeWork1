package com.moderntech.ecommerce.payment;

public enum PaymentStatus {
    PENDING("Ожидает"),
    SUCCESS("Успешно"),
    FAILED("Ошибка"),
    REFUNDED("Возврат"),
    PROCESSING("Обработка");

    private final String displayName;

    PaymentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
