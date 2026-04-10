package com.moderntech.ecommerce.payment;

public final class CreditCardPayment implements PaymentMethod {
    private final String cardNumber;
    private final String holderName;

    public CreditCardPayment(String cardNumber, String holderName) {
        this.cardNumber = cardNumber;
        this.holderName = holderName;
    }

    @Override
    public String methodName() { return "Банковская карта"; }

    @Override
    public String details() {
        String masked = "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
        return String.format("%s (%s)", masked, holderName);
    }
}
