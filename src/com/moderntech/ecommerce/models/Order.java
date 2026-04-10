package com.moderntech.ecommerce.models;

import com.moderntech.ecommerce.enums.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 0;

    private final String orderId;
    private final Customer customer;
    private final List<OrderItem> items;
    private final double totalAmount;
    private OrderStatus status;

    public Order(Customer customer, ShoppingCart cart) {
        this.orderId = "ORD-" + (++counter);
        this.customer = customer;
        this.items = new ArrayList<>();
        for (CartItem ci : cart.getItems()) {
            items.add(new OrderItem(ci.product(), ci.quantity(), ci.product().price()));
        }
        this.totalAmount = cart.getTotal();
        this.status = OrderStatus.PENDING;
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }

    public void setStatus(OrderStatus newStatus) {
        System.out.printf("  [Заказ %s] Статус: %s → %s%n",
                orderId, status.getDisplayName(), newStatus.getDisplayName());
        this.status = newStatus;
    }

    public void display() {
        System.out.println("\n===== ЗАКАЗ " + orderId + " =====");
        System.out.println(customer);
        System.out.println("Статус: " + status.getDisplayName());
        System.out.printf("| %-30s | %3s | %14s | %14s |%n", "Товар", "Кол", "Цена", "Подытог");
        System.out.println("|" + "-".repeat(32) + "|" + "-".repeat(5) + "|" + "-".repeat(16)
                + "|" + "-".repeat(16) + "|");
        for (OrderItem item : items) {
            System.out.println(item);
        }
        System.out.printf("%n  ИТОГО (с НДС): %.2f ₽%n", totalAmount);
    }
}
