package com.moderntech.ecommerce.payment;

public final class CashOnDelivery implements PaymentMethod {

    @Override
    public String methodName() { return "Наложенный платёж"; }

    @Override
    public String details() {
        return "Оплата при получении";
    }
}
