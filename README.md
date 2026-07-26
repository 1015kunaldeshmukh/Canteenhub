# 🍽️ CanteenHub – Centralized Food Service Management System

<p align="center">
  <img src="https://img.shields.io/badge/React-Frontend-61DAFB?logo=react" />
  <img src="https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F?logo=springboot" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql" />
  <img src="https://img.shields.io/badge/JWT-Authentication-orange" />
  <img src="https://img.shields.io/badge/License-MIT-blue" />
</p>

## 📖 Overview

CanteenHub is a **full-stack web application** that modernizes traditional canteen management by providing a centralized platform for customers, vendors, employees, and administrators.

The system enables online food ordering, secure authentication, digital payments, inventory management, analytics, and real-time order tracking through a responsive and user-friendly interface.

---

## ✨ Features

### 👨‍🎓 Customer
- User Registration & Login
- JWT Authentication
- Browse Food Menu
- Search & Filter Food
- Add to Cart
- Wishlist
- Place Orders
- Online Payment
- Order Tracking
- Order History
- Ratings & Reviews
- Notifications
- Profile Management

### 🏪 Vendor
- Vendor Dashboard
- Food Menu Management
- Inventory Management
- Order Management
- Employee Management
- Daily Sales Report
- Analytics Dashboard

### 👨‍💼 Admin
- Admin Dashboard
- User Management
- Vendor Management
- Employee Management
- Inventory Monitoring
- Order Monitoring
- Complaint Management
- Payment Monitoring
- Analytics
- Notifications

---

# 🏗️ Tech Stack

## Frontend
- React.js
- Redux Toolkit
- React Router
- Axios
- Bootstrap
- HTML5
- CSS3
- JavaScript

## Backend
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

## Database
- MySQL

## Tools
- Git
- GitHub
- Postman
- VS Code
- Eclipse
- MySQL Workbench

---

# 📁 Project Structure

```
CanteenHub
│
├── frontend
│   ├── src
│   ├── public
│   └── package.json
│
├── backend
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   ├── security
│   └── application.properties
│
└── database
```

---

# 🚀 Getting Started

## Prerequisites

- Java 17+
- Node.js 18+
- MySQL 8+
- Maven
- Git

---

## Installation

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/CanteenHub.git
```

### 2️⃣ Go to Project

```bash
cd CanteenHub
```

### 3️⃣ Setup MySQL

Create a database

```sql
CREATE DATABASE canteenhub;
```

Update your `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/canteenhub
spring.datasource.username=root
spring.datasource.password=your_password
```

---

### 4️⃣ Run Backend

```bash
cd backend

mvn clean install

mvn spring-boot:run
```

Backend runs on

```
http://localhost:8080
```

---

### 5️⃣ Run Frontend

```bash
cd frontend

npm install

npm start
```

Frontend runs on

```
http://localhost:3000
```

---

# 🔐 Authentication

- JWT Authentication
- Role Based Access Control
- Spring Security
- Password Encryption
- Secure REST APIs

---

# 📊 Main Modules

- Authentication
- User Management
- Vendor Management
- Employee Management
- Menu Management
- Cart
- Orders
- Payments
- Inventory
- Notifications
- Reviews
- Analytics Dashboard

---

# 📸 Screens

- Home Page
- Login
- Registration
- Customer Dashboard
- Vendor Dashboard
- Admin Dashboard
- Menu
- Cart
- Orders
- Payment
- Analytics

---

# 🎯 Objectives

- Digitalize canteen operations
- Reduce waiting time
- Improve inventory management
- Enable online payments
- Track orders in real time
- Increase customer satisfaction
- Provide business analytics

---

# 🌟 Future Enhancements

- AI Food Recommendation
- QR Code Ordering
- Loyalty Rewards
- Mobile App
- Chatbot Support
- AI Sales Prediction
- Cloud Deployment
- Multi-Canteen Support
- Voice Ordering
- Smart Inventory Prediction

---

# 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create your feature branch

```
git checkout -b feature-name
```

3. Commit changes

```
git commit -m "Added new feature"
```

4. Push branch

```
git push origin feature-name
```

5. Open a Pull Request

---

# ⭐ Show Your Support

If you like this project, please ⭐ the repository.

---

# 👨‍💻 Author

**Kunal Deshmukh**

📧 Email: 1015kunaldeshmukh@gmail.com

🔗 GitHub: https://github.com/1015kunaldeshmukh

---

# 📄 License

This project is licensed under the **MIT License**.

---

<p align="center">
Made with ❤️ using React.js, Spring Boot & MySQL
</p>
