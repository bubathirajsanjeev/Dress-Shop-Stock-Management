# Dress Shop Stock Management & Billing System

A starter full-stack Java project using Spring Boot 3.5.7, Java 17, Spring MVC, Thymeleaf, Spring Data JPA and MySQL.

## Included features

- Product management: add dress/product code, name, category, size, colour, selling price and opening stock.
- Product dropdown in billing (no product images); product code, price and available quantity are loaded from MySQL.
- Add multiple products and quantities to one bill.
- Discount selection: 0%, 5%, 10%, 15%, 20%, 25% or 30%.
- Payment method selection: Cash, UPI or Card.
- Bill is saved as `PAID` when the cashier confirms the payment in this starter application.
- Stock is reduced in the same database transaction as the bill save. A failed bill save rolls back stock changes.
- Pessimistic row locking helps prevent two simultaneous checkouts from overselling the same product.
- Printable receipt and recent bills list.
- Stock update screen and low-stock count.
- Sample products are inserted automatically on first startup.

> Payment note: Cash/Card/UPI are recorded as a cashier-confirmed payment method. This project does not connect to a bank, UPI app or payment gateway. For live digital payments, integrate a payment provider and only mark the bill PAID after verified provider confirmation/webhook.

## Requirements

- JDK 17 or later
- Maven 3.6+
- MySQL 8+

## 1. Create the database

Run in MySQL Workbench or MySQL command line:

```sql
CREATE DATABASE dress_shop_db;
```

The application creates/updates tables using Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

## 2. Configure MySQL username and password

Default configuration in `src/main/resources/application.properties` is:

- Username: `root`
- Password: `root`

Change the password to your own MySQL password, or set environment variables:

**Windows PowerShell**

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Optional database URL override: `DB_URL`.

## 3. Run the project

Open a terminal in the project folder and run:

```bash
mvn spring-boot:run
```

Or import the folder into Spring Tool Suite / IntelliJ IDEA / Eclipse as an existing Maven project, wait for Maven dependencies to download, then run `DressShopApplication.java`.

Open:

`http://localhost:8080`

## Sample product codes

| Code | Product | Price | Opening stock |
|---|---|---:|---:|
| ST123 | Men's Shirt | ₹500 | 25 |
| JP101 | Jeans Pant | ₹1,000 | 15 |
| TS201 | T-Shirt | ₹300 | 30 |
| SR301 | Saree | ₹1,500 | 12 |
| CD401 | Chudidar | ₹900 | 18 |

## Main URLs

- `/` — dashboard and billing
- `/products` — add products and update stock
- `/receipt/{billId}` — printable receipt
- `GET /api/products` — list active products
- `POST /api/products` — add product (JSON)
- `PUT /api/products/{id}/stock?quantity=20` — set available stock
- `POST /api/bills` — create paid bill and reduce stock

### Example create-bill JSON

```json
{
  "customerName": "Kumar",
  "customerPhone": "9876543210",
  "discountPercent": 10,
  "paymentMethod": "CASH",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 2, "quantity": 1 }
  ]
}
```

The server calculates all prices from the database; it does not trust prices sent by the browser. Discount is limited to 0–30 percent in this version. Change the limit in `ShopService` if your shop policy is different.

## Database tables

Hibernate creates these tables:

- `products`
- `bills`
- `bill_items`

## Important production improvements

This is a runnable learning/starter project, not a production-ready accounting or payment product. Before using it in a live shop, add authentication/roles, audit logs, payment gateway verification, tax configuration and invoices compliant with your local requirements, backups, return/refund workflows, and tests. Also review discount permissions and stock adjustment history.
