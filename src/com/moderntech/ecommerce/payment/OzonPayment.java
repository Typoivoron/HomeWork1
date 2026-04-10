package com.moderntech.ecommerce.payment;

import com.moderntech.ecommerce.models.Order;

public class OzonPayment implements Payment {

    @Override
    public String providerName() { return "Ozon"; }

    @Override
    public PaymentStatus pay(Order order, PaymentMethod method) {
        System.out.println("\n--- Оплата через Ozon ---");
        System.out.printf("  Заказ:    %s%n", order.getOrderId());
        System.out.printf("  Сумма:    %.2f ₽%n", order.getTotalAmount());
        System.out.printf("  Способ:   %s%n", method.methodName());
        System.out.printf("  Детали:   %s%n", method.details());
        System.out.println("  Подключение к платёжному шлюзу Ozon...");
        System.out.println("  Платёж обработан успешно ✓");
        return PaymentStatus.SUCCESS;
    }
}
