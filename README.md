🚀 Role-Based Authentication System using Spring Boot
🧠 Overview

This project is a simple Role-Based Authentication System built with Spring Boot, Spring Data JPA, and MySQL.
It demonstrates how to authenticate users based on their credentials and assign them roles like Admin and User, returning appropriate responses accordingly.

🏗️ Project Architecture

The project follows a clean 3-layered architecture:

Controller → Service → Repository → Database


Controller Layer – Handles HTTP requests and responses.

Service Layer – Contains the business logic for verifying user credentials.

Repository Layer – Interacts with the MySQL database using Spring Data JPA.

🧩 Features

✅ Authenticate users using username and password
✅ Role-based responses (Admin/User)
✅ RESTful APIs (tested via Postman)
✅ Database integration using MySQL
✅ Clean code with layered architecture
✅ Can be extended for JWT or Spring Security authentication

⚙️ Tech Stack

Java 17+

Spring Boot 3.x

Spring Data JPA

MySQL Database

Postman (for API testing)

Maven (for dependency management)

🗂️ Project Structure
src/
 ├── main/
 │   ├── java/com/example/demo/
 │   │   ├── controller/       # REST API layer
 │   │   ├── service/          # Business logic
 │   │   ├── repository/       # JPA repositories
 │   │   ├── entity/           # Entity classes
 │   │   └── RoleBasedAuthenticationApplication.java
 │   └── resources/
 │       ├── application.properties
 │       └── static / templates (if any)

🧮 Database Configuration (application.properties)
spring.application.name=RoleBasedAuthentication
server.port=9090

spring.datasource.url=jdbc:mysql://localhost:3306/spring_auth
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

🧱 Database Schema
Field	Type	Description
id	INT (PK)	Auto-generated ID
name	VARCHAR(255)	Username
password	VARCHAR(255)	User Password
role	VARCHAR(50)	Role (Admin/User)
🧰 API Endpoints
1️⃣ Verify User

POST /verify

Request Parameters (Query Params):

name = Amit
password = amit123


Example Request:

http://localhost:9090/verify?name=Amit&password=amit123


Response:

Welcome Admin


or

Welcome User


or

Invalid credentials

🧪 Testing in Postman

Open Postman.

Set method to POST.

Enter: http://localhost:9090/verify

Add two query params:

name → Amit

password → amit123

Click Send.

Observe the JSON response.

🧩 Future Enhancements

🔐 Add JWT or Spring Security for token-based authentication.

🧍 Add user registration API.

🧠 Encrypt passwords using BCrypt.

📊 Add role-based endpoints for Admin/User dashboards.

☁️ Deploy to cloud (AWS or Azure).
