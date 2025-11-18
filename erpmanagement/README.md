# Product Management API – Spring Boot Assignment

## 📌 Overview
This project is a Spring Boot RESTful API that provides complete CRUD operations for managing products.
It follows a layered architecture: Controller → Service → Repository with DTOs, validations, and global exception handling.

The application includes:
- CRUD APIs
- Input validation (JSR 380)
- Soft delete implementation
- Pagination, sorting, and searching
- Swagger (OpenAPI 3) documentation
- MySQL database integration
- ModelMapper for DTO mapping
- **Basic Authentication (Spring Security)** ✔️

---

## 🚀 Features
### 🔹 Functional Features
- Add a new product
- Update existing product
- Get product by ID
- Delete product (soft delete)
- List all products with pagination, sorting & search

### 🔹 Technical Features
- DTO + Entity separation
- Global exception handling
- Custom validation messages
- Swagger UI
- JPA + Hibernate
- **Basic Auth Security with custom realm**

---

## 🧰 Tech Stack
| Component      | Technology |
|----------------|------------|
| Language       | Java 25 |
| Framework      | Spring Boot 3.5 |
| Database       | MySQL |
| ORM            | JPA / Hibernate |
| Build Tool     | Maven |
| Documentation  | Springdoc OpenAPI |
| Mapper         | ModelMapper |
| Validation     | Jakarta Bean Validation |
| Security       | Spring Security (Basic Auth) |

---

## ⚙️ Setup Instructions
### 1️⃣ Clone the Repository
```bash
git clone https://github.com/Goutam-09/erpmanagement.git
cd erpmanagement
```

---

### 2️⃣ Configure Database (`application.yaml`)
```yaml
spring:
  application:
    name: erpmanagement

  security:
    user:
      name: goutam-09
      password: goutam@123

  datasource:
    url: jdbc:mysql://localhost:3306/productdb?createDatabaseIfNotExist=true
    username: root
    password: Java@2023
    driver-class-name: com.mysql.cj.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect
```

---

### 3️⃣ Build the Project
```bash
mvn clean install
```

### 4️⃣ Run the Application
```bash
mvn spring-boot:run
```

👉 App runs at: http://localhost:8080

---

## 🔐 Authentication (Basic Auth)
All APIs (except Swagger UI) are protected with **Basic Authentication**.

### 🔑 Default Credentials
```
Username: admin
Password: admin123
```

### 🔥 Security Configuration (Summary)
```java
http
   .csrf(csrf -> csrf.disable())
   .authorizeHttpRequests(auth -> auth
        .requestMatchers(
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/api-docs/**"
        ).permitAll()
        .anyRequest().authenticated()
   )
   .sessionManagement(session ->
        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
   )
   .httpBasic(Customizer.withDefaults());
```

---

## 📚 Swagger Documentation
👉 http://localhost:8080/swagger-ui/index.html

*(Swagger is not secured for easy testing.)*

---

## 📦 API Endpoints
- **POST** `/api/v1/product/create`
- **PUT** `/api/v1/product/update`
- **GET** `/api/v1/product/{productId}`
- **GET** `/api/v1/product/delete/{productId}`
- **POST** `/api/v1/product/list`

---

## 🛡 Validation Rules
| Field       | Rule |
|-------------|------|
| name        | Required, max 50 chars |
| description | Required, max 100 chars |
| price       | Required, > 0 |

---

## ❗ Global Exception Handling
- Resource Not Found (404)
- Already Exists (400)
- Bad Request (400)
- Validation Errors (400)
- Method Not Allowed (405)

---

## 👨‍💻 Author
**Goutam Barfa**  
Spring Boot Assignment – Product Management API
# erpmanagement
