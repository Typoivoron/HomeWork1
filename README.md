# Консольное приложение электронной коммерции

**Дисциплина:** Современные технологии программирования

---

## Описание

Консольное Java-приложение интернет-магазина электроники, демонстрирующее объектно-ориентированный дизайн. Приложение реализует каталог товаров, корзину покупок с расчётом НДС, оформление заказов и оплату через различных провайдеров (Ozon, Wildberries) с использованием паттерна «Стратегия».

---

## Команда

```
Группа: Пи24-1в
Команда: Левченко

Студенты:
1. Левченко Максим Васильевич — порядковый номер в группе: 7
```

---

## Запуск в IntelliJ IDEA

1. Откройте IntelliJ IDEA Community Edition.
2. **File → Open** → выберите корневую папку проекта.
3. Убедитесь, что JDK 17+ настроен: **File → Project Structure → Project → SDK**.
4. Перейдите к файлу `src/com/moderntech/ecommerce/main/ECommerceApp.java`.
5. Нажмите зелёную кнопку ▶ рядом с методом `main` или используйте **Shift+F10**.

---

## Структура проекта

```
com/moderntech/ecommerce/
├── main/
│   └── ECommerceApp.java          — точка входа
├── models/
│   ├── Product.java               (record)
│   ├── Customer.java              (класс)
│   ├── ShoppingCart.java           (класс)
│   ├── Order.java                  (класс)
│   ├── CartItem.java              (record)
│   └── OrderItem.java             (record)
├── payment/
│   ├── Payment.java               (interface — Стратегия)
│   ├── PaymentMethod.java         (sealed interface)
│   ├── CreditCardPayment.java     (final, implements PaymentMethod)
│   ├── DigitalWalletPayment.java  (final, implements PaymentMethod)
│   ├── CashOnDelivery.java        (final, implements PaymentMethod)
│   ├── OzonPayment.java           (implements Payment)
│   ├── WildberriesPayment.java    (implements Payment)
│   └── PaymentStatus.java         (enum)
└── enums/
    ├── OrderStatus.java           (enum)
    └── ProductCategory.java       (enum)
```

---

## Ключевые решения

- **Records** (`Product`, `CartItem`, `OrderItem`) — неизменяемые данные с автоматической генерацией `equals`, `hashCode`, `toString`.
- **Sealed interface** `PaymentMethod` с тремя разрешёнными реализациями — обеспечивает исчерпывающую проверку способов оплаты.
- **Паттерн «Стратегия»** — интерфейс `Payment` позволяет подключать разных провайдеров (`OzonPayment`, `WildberriesPayment`) без изменения клиентского кода.
- **`HashMap`** для каталога товаров (быстрый доступ по ID), **`ArrayList`** для хранения позиций корзины и заказа.
- **НДС 20%** рассчитывается автоматически в `ShoppingCart`.

---

## Скриншот работы

![Каталог и корзина](screenshot1.png)

![Заказ и оплата](screenshot2.png)

![Итоговая сводка](screenshot3.png)

![Результат работы](screenshot4.png)
