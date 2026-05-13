# 📦 InventoryApp

![Java](https://img.shields.io/badge/Java-JDK%2017+-orange?style=flat-square&logo=java)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-Servlet%205.0-blue?style=flat-square)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15+-336791?style=flat-square&logo=postgresql)
![Tomcat](https://img.shields.io/badge/Apache%20Tomcat-11-yellow?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![Version](https://img.shields.io/badge/Version-2.0-purple?style=flat-square)

A **Java Servlet-based Inventory Management System** built with **MVC architecture** and **PostgreSQL**, featuring a modern dark-themed UI and role-based access control.

---

## 🚀 Features

### 👨‍💻 Role-Based Access
| Role | Capabilities |
|------|-------------|
| **DEO** | Add new products (with supplier & uniqueness validation) |
| **POS** | Process sales, auto-deduct stock, view sales history |
| **MGR** | View all products with stock badges, low stock alerts, full sales report |

### ✨ What's in v2.0
- 🎨 **Modern dark UI** — consistent across all pages via `UIHelper`
- 🔐 **Session guards** — all pages redirect to login if unauthenticated
- 🚪 **Logout** — proper session invalidation
- 📋 **Role-based Dashboard** — clean icon-based navigation per role
- 📦 **All Products view** — MGR sees full inventory with Out of Stock / Low Stock / OK badges
- 📊 **Sales History** — every sale is persisted and viewable by POS & MGR
- 🔄 **PRG pattern** — POST/Redirect/GET on all forms to prevent duplicate submissions
- 🛠️ **Proper DB connections** — try-with-resources, fresh connection per request (no stale connections)
- 🧹 **Clean DAO layer** — `getAllProducts()`, `mapProduct()` helper, no raw SQL in servlets

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|------------|
| Frontend | HTML5, CSS (dark theme) |
| Backend | Java Servlets (Jakarta EE 5.0) |
| Database | PostgreSQL 15+ |
| Pattern | MVC + PRG |
| Server | Apache Tomcat 11 |
| Language | Java JDK 17+ |

---

## 🏗️ Project Structure
```
InventoryApp/
├── src/java/com/company/
│   ├── dao/
│   │   ├── DBConnection.java        ← fresh connection per request
│   │   ├── ProductDAO.java          ← getAllProducts(), try-with-resources
│   │   ├── SalesDAO.java
│   │   ├── SupplierDAO.java
│   │   └── UserDAO.java
│   ├── model/
│   │   ├── Product.java
│   │   ├── Sale.java
│   │   ├── Supplier.java
│   │   └── User.java
│   ├── servlet/
│   │   ├── AddProductServlet.java   ← PRG, session guard
│   │   ├── AllProductsServlet.java  ← MGR only, stock badges
│   │   ├── DashboardServlet.java    ← role-based nav
│   │   ├── LoginServlet.java        ← redirects to dashboard
│   │   ├── LogoutServlet.java       ← session invalidation
│   │   ├── LowStockServlet.java     ← stock < 50 alert
│   │   ├── SalesHistoryServlet.java ← full sales log
│   │   └── SalesServlet.java        ← sale + stock deduction + history record
│   └── util/
│       └── UIHelper.java            ← shared dark theme, navbar, footer
├── web/
│   ├── WEB-INF/web.xml
│   └── index.html                   ← dark login page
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

## ⚙️ Setup & Run

1. **Clone the repo**
   ```bash
   git clone https://github.com/Tejaswi1258/Java-fullstack.git
   cd Java-fullstack
   ```

2. **Configure DB credentials** in `src/java/com/company/dao/DBConnection.java`
   ```java
   private static final String URL = "jdbc:postgresql://localhost:5432/inventory";
   private static final String USER = "postgres";
   private static final String PASSWORD = "your_password";
   ```

3. **Run the SQL** from the Database Setup section above in psql or pgAdmin

4. **Deploy** the project to Apache Tomcat 11 using NetBeans or manually build with `build.xml`

5. **Access** at `http://localhost:8080/InventoryApp/`

---

## 🔐 Authentication Flow
```
Login → Validate credentials → Session created → DashboardServlet
                                                        ↓
                                            DEO → Add Product
                                            POS → Make Sale → Sales History
                                            MGR → Low Stock | All Products | Sales Report
                                                        ↓
                                               LogoutServlet → Session invalidated → Login
```

---

## 🚀 Future Enhancements
- 📧 Email alerts when stock drops below threshold
- 📊 Chart.js analytics dashboard for MGR
- ☁️ AWS deployment with RDS PostgreSQL
- 🧠 ML-based stock demand forecasting
- 🔒 BCrypt password hashing

---

## 👨‍💻 Author
**Nishant (The Great Nish)**
- GitHub: [@nishant-cipher](https://github.com/nishant-cipher)

## 🪪 License
MIT License — Copyright (c) 2025 Nishant
