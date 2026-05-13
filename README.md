# 📦 InventoryApp
A **Java Servlet-based Inventory Management System** built with **MVC architecture** and **PostgreSQL**, featuring a modern dark-themed UI and role-based access control.

---

## 🚀 Features

### 👨‍💻 Role-Based Access
| Role | Capabilities |
|------|-------------|
| **DEO** | Add new products (with supplier & uniqueness validation) |
| **POS** | Process sales, auto-deduct stock, view sales history |
| **MGR** | View all products with stock badges, low stock alerts, full sales report |

### ✨ New in v2
- 🎨 **Modern dark UI** — consistent across all pages via `UIHelper`
- 🔐 **Session guards** — all pages redirect to login if unauthenticated
- 🚪 **Logout** — proper session invalidation
- 📋 **Role-based Dashboard** — clean icon-based navigation per role
- 📦 **All Products view** — MGR sees full inventory with Low Stock / OK badges
- 📊 **Sales History** — every sale is persisted and viewable by POS & MGR
- 🔄 **PRG pattern** — POST/Redirect/GET on forms to prevent duplicate submissions

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|------------|
| Frontend | HTML5, CSS (dark theme) |
| Backend | Java Servlets (Jakarta EE) |
| Database | PostgreSQL |
| Pattern | MVC + PRG |
| Server | Apache Tomcat 11 |
| Language | Java (JDK 17+) |

---

## 🏗️ Project Structure
```
InventoryApp/
├── src/java/com/company/
│   ├── dao/
│   │   ├── DBConnection.java
│   │   ├── ProductDAO.java
│   │   ├── SalesDAO.java        ← NEW
│   │   ├── SupplierDAO.java
│   │   └── UserDAO.java
│   ├── model/
│   │   ├── Product.java
│   │   ├── Sale.java            ← NEW
│   │   ├── Supplier.java
│   │   └── User.java
│   ├── servlet/
│   │   ├── AddProductServlet.java
│   │   ├── AllProductsServlet.java  ← NEW
│   │   ├── DashboardServlet.java    ← NEW
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java       ← NEW
│   │   ├── LowStockServlet.java
│   │   ├── SalesHistoryServlet.java ← NEW
│   │   └── SalesServlet.java
│   └── util/
│       └── UIHelper.java            ← NEW
├── web/
│   ├── WEB-INF/web.xml
│   └── index.html
├── build.xml
└── README.md
```

---

## 💾 Database Setup (PostgreSQL)

```sql
CREATE DATABASE inventory;

\c inventory;

CREATE TABLE users (
    userid VARCHAR(20) PRIMARY KEY,
    password VARCHAR(50),
    fullname VARCHAR(50),
    role VARCHAR(10) CHECK (role IN ('DEO','POS','MGR'))
);

INSERT INTO users VALUES
('admin','admin123','Administrator','MGR'),
('nish','nish123','The Great Nish','DEO'),
('user1','user123','Sample User 1','POS');

CREATE TABLE supplier (
    supplierid VARCHAR(20) PRIMARY KEY,
    name VARCHAR(50),
    contact VARCHAR(15),
    email VARCHAR(50)
);

CREATE TABLE product (
    productid VARCHAR(20) PRIMARY KEY,
    name VARCHAR(50),
    supplierid VARCHAR(20) REFERENCES supplier(supplierid),
    stockavailable INT,
    openingstock INT,
    lastsupplydate DATE,
    unitprice NUMERIC(10,2)
);

-- NEW: Sales history table
CREATE TABLE sales (
    saleid SERIAL PRIMARY KEY,
    productid VARCHAR(20),
    productname VARCHAR(50),
    soldby VARCHAR(50),
    quantity INT,
    totalprice NUMERIC(10,2),
    saledate TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 🔐 Authentication Flow
```
Login → Validate credentials → Session created → DashboardServlet
                                                      ↓
                                          DEO: Add Product
                                          POS: Make Sale → Sales History
                                          MGR: Low Stock | All Products | Sales Report
                                                      ↓
                                               LogoutServlet → Session invalidated
```

---

## 🚀 Future Enhancements
- 📧 Email alerts when stock drops below threshold
- 📊 Chart.js analytics dashboard for MGR
- ☁️ AWS deployment with RDS PostgreSQL
- 🧠 ML-based stock demand forecasting

---

## 👨‍💻 Author
**Nishant (The Great Nish)**
- GitHub: [@nishant-cipher](https://github.com/nishant-cipher)
- Contact: nishant.cipher@gmail.com

## 🪪 License
MIT License — Copyright (c) 2025 Nishant
