# 🛒 Minimal E-Commerce Backend API (Spring Boot + MongoDB)

This project is a **minimal e-commerce backend system** built using **Spring Boot** and **MongoDB Atlas**.  
It supports product listing, cart management, order creation, mock payment processing, and webhook-based order status updates.

This project was implemented as part of an **in-class assignment** and demonstrates clean backend architecture using **DTOs, Services, Controllers, and Repositories**.

---

## 🎯 Features

- Create and list products
- Add products to cart
- View and clear cart
- Create orders from cart
- Initiate payments (mock payment service)
- Handle payment webhook callbacks
- Update order status after payment
- Tested using Postman

---

## 🏗️ Architecture Overview

Controller → DTO → Service → Repository → MongoDB

- **Controller**: Handles HTTP requests
- **DTOs**: Used for request/response (no entity exposure)
- **Service**: Business logic and DTO → Entity conversion
- **Repository**: MongoDB data access
- **Webhook**: Simulates async payment callbacks

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- MongoDB Atlas
- Maven
- Postman

---

## 📊 Database Schema (Entities)

- User
- Product
- CartItem
- Order
- OrderItem
- Payment

MongoDB automatically generates IDs for all entities.

---

## ⚙️ Configuration

### `application.properties`

```properties
spring.application.name=ecommerce
```
🔗 API Endpoints
📦 Product APIs

POST /api/products – Create product

GET /api/products – List all products

🛒 Cart APIs

POST /api/cart/add – Add item to cart

GET /api/cart/{userId} – View cart

DELETE /api/cart/{userId}/clear – Clear cart

userId is assumed (authentication is out of scope).

📄 Order APIs

POST /api/orders – Create order from cart

GET /api/orders/{orderId} – Get order details

💳 Payment APIs (Mock)

POST /api/payments/create – Create payment

🔔 Webhook API

POST /api/webhooks/payment – Payment callback (SUCCESS / FAILED)

🔄 Order Flow

Create products

Add items to cart

Create order (status: CREATED)

Create payment (status: PENDING)

Trigger webhook

Order status updated to PAID / FAILED

🧪 Testing

All APIs were tested using Postman.

Sample Webhook Payload
{
  "orderId": "ORDER_ID",
  "status": "SUCCESS"
}

🎓 Key Concepts Demonstrated

DTO-based API design

Service-layer business logic

MongoDB document modeling

One-to-many relationships

Webhook pattern for async processing

Clean architecture principles

🚫 Out of Scope

Authentication / Authorization

Real payment gateway integration (Razorpay is optional bonus)

Frontend UI

✅ Conclusion

This project demonstrates a complete backend workflow for an e-commerce system with clean separation of concerns, mock payment processing, and webhook-based order updates.
server.port=8080
spring.data.mongodb.uri=${MONGODB_URI}
