# 📚 EC-OnlineBookStore – Spring Boot E-Commerce Backend

A complete backend system for an **Online Book Store**, built using **Spring Boot 3**, **Spring Data JPA**, **MySQL**, **Swagger**, and **Apache POI**.  
This project demonstrates real-world e-commerce workflows such as product (book) management, cart handling, order placement, user management, file uploads, and Excel-based bulk book import.

---

## 🚀 Features

### 🧑‍💻 User Management
- User registration & login  
- DTO validation  
- Secure credential handling  

### 📚 Book Management
- Add, update, delete books  
- View all books  
- Search by title, author, category  

### 📥 Excel Upload (Bulk Book Import)
- Upload `.xlsx` files containing multiple books  
- Apache POI integration  
- Row-level validation & error reporting  

### 🛒 Cart Module
- Add books to cart  
- Remove books  
- Update quantity  
- Auto line-total calculation  
- Stock validation  

### 📦 Order Management
- Place order from cart  
- Validate stock availability  
- Calculate total amount  
- Create order + order items  
- Clear cart after checkout  
- Fully transactional workflow  

### 🖼 File Upload
- Upload book images/documents  
- Serve/download files  
- Metadata stored in MySQL  

### ⚠ Global Exception Handling
- Centralized exception handling  
- `@ControllerAdvice` + custom exceptions  
- Consistent error responses  

### 📘 Swagger Documentation
Explore REST APIs using Swagger UI:

```

[http://localhost:9090/swagger-ui/index.html](http://localhost:9090/swagger-ui/index.html)

```

---

## 🏗 Project Architecture

```

Controller Layer  → Handles REST API requests
Service Layer     → Business logic & transactions
Repository Layer  → Database access using JPA
Entity Layer      → JPA entities mapped to MySQL tables
DTO Layer         → Request/Response models
Exception Layer   → Global exception handling
Utility Layer     → Common helpers, constants, file utils

```

---

## 🗄 Database Design (MySQL)

### Main Tables:
- users  
- books  
- cart_items  
- orders  
- order_items  
- files  
- excel_upload_records  

### Relationships:
```

User (1) ---- (M) Orders
Order (1) --- (M) Order_Items
User (1) ---- (M) Cart_Items
Book (1) ---- (M) Cart_Items
Book (1) ---- (M) Order_Items

```

---

## 🛠 Tech Stack

**Backend:**  
- Spring Boot 3  
- Spring Web  
- Spring Data JPA  
- Lombok  
- Spring Cloud Config  
- Validation (Jakarta)  

**Database:**  
- MySQL 8+  

**File & Excel Handling:**  
- Spring Multipart  
- Apache POI  

**Tools:**  
- Swagger / OpenAPI  
- Maven  
- DevTools  

---

## 📂 Project Structure

```

src/main/java/com/nit/sj
│
├── controller          # REST APIs
├── service             # Business logic interfaces
├── serviceImpl         # Implementations
├── repository          # JPA repositories
├── entity              # Database entities
├── model               # DTOs
├── exceptions          # Custom exceptions + handler
└── utility             # Helpers, constants, file utils

```

---

## 🔥 Key Endpoints

### User
```

POST  /userregisters
POST  /userlogin
GET   /userDetails/{id}
POST  /userregistersuploadmulti
GET   /getAllUsers

```

### Books
```

POST   /savebooks
GET    /getAllBooks
GET    /getCustBook/{id}"
PUT    /books/{id}
DELETE /books/{id}
POST   /uploadExcelFile

```

### Cart
```

POST   /addcart
GET    /cart/{userId}
PUT    /cart/{cartItemId}
DELETE /addcart/{id}"

```

### Orders
```

POST   /orderplaced
GET    /orders/{orderId}
GET    /orders/user/{userId}

```

### Files
```

POST   /uploadfiles
POST   /uploadmultifiles
GET    /files/{fileId}/download

---

## ⚙ How to Run the Project

### 1️⃣ Create MySQL Database
```sql
CREATE DATABASE online_book_store;
````

### 2️⃣ Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/online_book_store
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
springdoc.api-docs.path=/v3/api-docs
```

### 3️⃣ Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

### 4️⃣ Open Swagger UI

```
http://localhost:9090/swagger-ui/index.html
```

---

## 🧪 Testing

* Postman / Swagger
* Spring Boot Test (JUnit)
* MockMvc for controller testing

---

## 📌 Key Highlights

* Bulk Excel import using Apache POI
* Full e-commerce order lifecycle
* Transactional order processing
* Clean layered architecture
* Production-ready exception handling
* File upload & download APIs
* Fully documented REST APIs

---

