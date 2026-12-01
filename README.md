# Shopping Billing System

## Overview

A console-based Shopping Billing System developed using Java that simulates supermarket billing operations. It allows customers to purchase multiple products, calculates discounts and GST, validates inputs and generates a final bill.

## Features

- Interactive product menu.
- Multiple product purchases.
- Quantity and product ID validation.
- Individual item cost calculation.
- Automatic total bill calculation.
- Purchase-based discounts.
- GST calculation after discount.
- Empty checkout handling.
- Final bill generation.

## Product Catalogue

| Product ID | Product | Price |
|---|---|---|
| 1 | Rice | Rs. 60/kg |
| 2 | Sugar | Rs. 45/kg |
| 3 | Milk | Rs. 30/packet |
| 4 | Bread | Rs. 40/packet |
| 5 | Oil | Rs. 150/litre |
| 6 | Checkout | — |

## Discount Structure

| Purchase Amount | Discount |
|---|---|
| Below Rs. 500 | 0% |
| Rs. 500 to below Rs. 1,000 | 5% |
| Rs. 1,000 to below Rs. 2,000 | 10% |
| Rs. 2,000 and above | 15% |

A fixed GST of 5% is applied to the amount remaining after the discount for simulation purposes.

## Technologies Used

- Java
- Scanner class
- Conditional statements
- Switch statements
- Looping statements
- Arithmetic and logical operators

## Getting Started

### Prerequisites

Java Development Kit (JDK) 17 or later.

### Compile and Run

    javac ShoppingBill.java
    java ShoppingBill

## Sample Output

    Enter product id: 1
    Enter quantity of product: 10
    Item cost: Rs.600.0

    Enter product id: 5
    Enter quantity of product: 4
    Item cost: Rs.600.0

    Enter product id: 6

    FINAL BILL
    Total purchase: Rs. 1200.0
    Discount: 10.0%
    Discount amount: Rs.120.0
    After discount: 1080.0
    GST(5%): 54.0
    Final Payable amount: 1134.0

## Learning Outcomes

- Developing interactive console-based applications.
- Applying Java fundamentals to real-world problems.
- Implementing discount and tax calculations.
- Managing cumulative purchase amounts.
- Validating user inputs.
- Improving debugging and problem-solving skills.

## Current Limitations

- Products and prices are hardcoded.
- Purchase data is not permanently stored.
- Non-numeric input handling is not implemented.
- Monetary calculations use the double data type.
- GST rates are simplified for educational purposes.

## Future Enhancements

- Itemized receipt generation.
- Customer membership discounts.
- Payment processing and change calculation.
- Inventory management.
- Exception handling.
- Object-oriented implementation.
- Database integration.

## Purpose

This project was developed for educational purposes to strengthen Java programming fundamentals and practical problem-solving skills by simulating a real-world shopping billing system.