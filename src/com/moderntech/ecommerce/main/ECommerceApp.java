package com.moderntech.ecommerce.main;

import com.moderntech.ecommerce.enums.OrderStatus;
import com.moderntech.ecommerce.enums.ProductCategory;
import com.moderntech.ecommerce.models.*;
import com.moderntech.ecommerce.payment.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ECommerceApp {

    public static void main(String[] args) {

        // ======== 1. Каталог товаров (HashMap) ========
        Map<String, Product> catalog = new HashMap<>();
        catalog.put("P001", new Product("P001", "iPhone 15 Pro", ProductCategory.SMARTPHONE, 129990.0, 10));
        catalog.put("P002", new Product("P002", "MacBook Air M3", ProductCategory.LAPTOP, 149990.0, 5));
        catalog.put("P003", new Product("P003", "iPad Air", ProductCategory.TABLET, 79990.0, 8));
        catalog.put("P004", new Product("P004", "AirPods Pro 2", ProductCategory.ACCESSORY, 24990.0, 20));
        catalog.put("P005", new Product("P005", "Sony Alpha A7 IV", ProductCategory.CAMERA, 219990.0, 3));

        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         КАТАЛОГ ТОВАРОВ                                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════╝");
        System.out.printf("| %-6s | %-30s | %-12s | %12s | %9s |%n",
                "ID", "Название", "Категория", "Цена", "Остаток");
        System.out.println("|" + "-".repeat(8) + "|" + "-".repeat(32) + "|" + "-".repeat(14)
                + "|" + "-".repeat(14) + "|" + "-".repeat(11) + "|");

        List<Product> sortedProducts = new ArrayList<>(catalog.values());
        sortedProducts.sort((a, b) -> a.id().compareTo(b.id()));
        for (Product p : sortedProducts) {
            System.out.println(p);
        }

        // ======== 2. Покупатель ========
        Customer customer = new Customer("C001", "Иванов Иван Иванович",
                "ivanov@mail.ru", "г. Москва, ул. Пушкина, д. 10");
        System.out.println("\n" + customer);

        // ======== 3. Корзина ========
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(catalog.get("P001"), 1);  // iPhone
        cart.addItem(catalog.get("P004"), 2);  // AirPods x2
        cart.addItem(catalog.get("P003"), 1);  // iPad
        cart.display();

        // ======== 4. Оформление заказа ========
        Order order = new Order(customer, cart);
        order.display();

        // Изменение статуса
        order.setStatus(OrderStatus.CONFIRMED);
        order.setStatus(OrderStatus.PROCESSING);

        // ======== 5. Три платёжных сценария ========
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ПЛАТЁЖНЫЕ СЦЕНАРИИ                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        // Сценарий 1: Ozon + банковская карта
        Payment ozonPayment = new OzonPayment();
        PaymentMethod card = new CreditCardPayment("4276123456789012", "IVANOV IVAN");
        PaymentStatus status1 = ozonPayment.pay(order, card);
        System.out.println("  Статус платежа: " + status1.getDisplayName());

        // Сценарий 2: Wildberries + электронный кошелёк
        Payment wbPayment = new WildberriesPayment();
        PaymentMethod wallet = new DigitalWalletPayment("wallet-ivanov@yandex.ru");
        PaymentStatus status2 = wbPayment.pay(order, wallet);
        System.out.println("  Статус платежа: " + status2.getDisplayName());

        // Сценарий 3: Ozon + наложенный платёж
        PaymentMethod cod = new CashOnDelivery();
        PaymentStatus status3 = ozonPayment.pay(order, cod);
        System.out.println("  Статус платежа: " + status3.getDisplayName());

        // ======== 6. Обновление статуса и итоговая сводка ========
        order.setStatus(OrderStatus.SHIPPED);
        order.setStatus(OrderStatus.DELIVERED);

        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ИТОГОВАЯ СВОДКА                           ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        order.display();
        System.out.println("\n  Провайдер 1: " + ozonPayment.providerName() + " — " + status1.getDisplayName());
        System.out.println("  Провайдер 2: " + wbPayment.providerName() + " — " + status2.getDisplayName());
        System.out.println("  Провайдер 3: " + ozonPayment.providerName() + " (наложенный) — " + status3.getDisplayName());
        System.out.println("\n  Заказ выполнен. Спасибо за покупку!");
    }
}
