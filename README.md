# Pharmacy Ordering System

A console-based pharmacy ordering system written in Java. It simulates a pharmacy inventory and point-of-sale workflow, supporting product browsing, cart management, discounts, checkout, and restocking.

## Prerequisites

You need the Java Development Kit (JDK) installed on your system.

### Checking for Java
```bash
java -version
```
If Java is not installed, download it from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/).

## How to Run

### Option 1: Using the provided shell script (recommended)
```bash
./run.sh PharmacyOrderingSystem.java
```
> Make it executable first if needed: `chmod +x run.sh`

### Option 2: Manual compile and run
```bash
javac PharmacyOrderingSystem.java
java PharmacyOrderingSystem
```

### Option 3: Quick run (Java 11+)
```bash
java PharmacyOrderingSystem.java
```

## Features

- **View Inventory** — Display all 16 pre-loaded pharmacy products with product code, name, price, and stock level.
- **Search Product** — Search products by keyword (case-insensitive name match).
- **Add to Cart** — Add items to your cart by product code; enter `0` to list all products inline. Stock is reserved on add.
- **View Cart** — Display all cart items with quantities, line totals, and subtotal.
- **Checkout** — Review a receipt, apply a discount code, confirm or cancel the purchase.
  - Supported discount codes:
    - `SENIOR20` — 20% senior citizen discount
    - `PWD15` — 15% PWD discount
    - `NONE` — no discount
- **Reports & Restock** — Admin sub-menu with:
  - Low Stock Report — lists all items with fewer than 5 units in stock
  - Restock Item — add stock to any product by code

## Product Catalogue

The system starts with 16 pre-seeded products including common medicines such as Amoxicillin, Paracetamol, Ibuprofen, Metformin, Vitamin C, and more. Stock quantities are randomized on each launch (0–19 units per product).
