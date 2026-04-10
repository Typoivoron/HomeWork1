package com.moderntech.ecommerce.payment;

import com.moderntech.ecommerce.models.Order;

public class WildberriesPayment implements Payment {

    @Override
    public String providerName() { return "Wildberries"; }

    @Override
    public PaymentStatus pay(Order order, PaymentMethod method) {
        System.out.println("\n--- Оплата через Wildberries ---");
        System.out.printf("  Заказ:    %s%n", order.getOrderId());
        System.out.printf("  Сумма:    %.2f ₽%n", order.getTotalAmount());
        System.out.printf("  Способ:   %s%n", method.methodName());
        System.out.printf("  Детали:   %s%n", method.details());
        System.out.println("  Подключение к платёжному шлюзу Wildberries...");
        System.out.println("  Платёж обработан успешно ✓");
        return PaymentStatus.SUCCESS;
    }
}
