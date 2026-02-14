# 🤖 AI Code Documentation Generator

A **production-ready Spring Boot backend application** that converts source code into structured documentation using AI and allows exporting the result as a professional PDF.

This project demonstrates **AI integration, file handling, secure architecture, and PDF generation** in a real-world backend system.

---

## 📌 Features Overview

### 📂 File Upload Module

* Upload source code files (`.java`, `.py`, `.js`, etc.)
* Secure file validation
* Extract and process code content
* Supports multiple programming languages

### 🤖 AI Documentation Engine

* Integration with Groq LLM API
* Generates:
  * Class descriptions
  * Method explanations
  * Parameter & return details
  * Flow summaries
* Structured and clean documentation output

### 📄 PDF Export Module

* Convert generated documentation to PDF
* Professional formatting
* Download via REST endpoint
* Dynamic content generation

### 🗄 Persistence Layer

* Stores:
  * Original code
  * Language type
  * Generated documentation
  * Timestamp
* Enables future retrieval & tracking

---

## 🛠 Tech Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Web
* Spring Data JPA (Hibernate)
* Bean Validation
* Global Exception Handling

### AI Integration

* Groq API (LLM)

### PDF Engine

* iText 7

### Database

* MySQL

### Tools

* Maven
* Postman
* Git & GitHub

---

## 📂 Project Structure

```
src/main/java/com/docgen/
│
├── controller/     # REST Controllers
├── dto/            # Request / Response DTOs
├── entity/         # JPA Entities
├── repository/     # JpaRepository Interfaces
├── service/        # Business Logic (AI + PDF)
├── config/         # Configuration Classes
└── exception/      # Global Exception Handling
```

---

## 🔄 Application Workflow

1️⃣ User uploads source code file  
2️⃣ Backend reads file content  
3️⃣ AI generates structured documentation  
4️⃣ Documentation is saved in database  
5️⃣ User downloads documentation as PDF  

---

## 🔑 API Endpoints

### 📤 Upload Source Code

```
POST /api/docs/upload
```

Request:
* Multipart file
* Programming language parameter

Response:
* Generated documentation
* Saved record ID

---

### 📥 Download Documentation as PDF

```
GET /api/docs/download/{id}
```

Response:
* Returns downloadable PDF file

---

## 🛡 Validation & Security

* File type validation
* Empty file handling
* Structured exception responses
* Sensitive configuration excluded via `.gitignore`
* Layered architecture for maintainability

---

## 🚀 Getting Started

### 1️⃣ Clone Repository

```
git clone https://github.com/your-username/ai-doc-generator.git
cd ai-doc-generator
```

### 2️⃣ Configure Database

Create database:

```
CREATE DATABASE docgen_db;
```

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/docgen_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3️⃣ Add Groq API Key

```
groq.api.key=your_api_key
```

### 4️⃣ Run Application

```
mvn spring-boot:run
```

---

## 📖 API Testing

Use Postman to test:

* File upload endpoint
* PDF download endpoint

---

## 📅 Project Scope

Designed as a real-world backend system to demonstrate:

* AI API integration
* File processing
* Dynamic PDF generation
* REST API design
* Clean layered architecture

---

## 👨‍💻 Author

Nikhil Kute  
Java Backend Developer  

---

## 📜 License

This project is developed for learning and portfolio purposes.
