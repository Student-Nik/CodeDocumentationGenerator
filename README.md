🚀 Code Documentation & Generation API

AI-powered Spring Boot application that generates clean, structured documentation from source code files and allows users to download the generated documentation as a PDF.

📌 Features
✅ 1. Code Upload Support

Upload source code files (.java, .py, etc.)

File validation before processing

Reads file content securely using MultipartFile

✅ 2. AI-Based Documentation Generation

Sends uploaded code to AI model (Groq API)

Generates:

Method descriptions

Class explanations

Flow summary

Inline documentation

Stores generated documentation in database

✅ 3. PDF Download Support

Convert generated documentation into PDF

Professional formatting

Download using REST endpoint

Auto-generated file name

✅ 4. Database Storage

Saves:

Original Code

Programming Language

Generated Documentation

Timestamp

🏗️ Tech Stack

Java 17+

Spring Boot

Spring Web

Spring Data JPA

MySQL

Groq API (LLM Integration)

iText (PDF Generation)

Maven

📂 Project Structure
src/
 ├── controller/
 ├── service/
 ├── repository/
 ├── entity/
 ├── config/
 └── resources/

🔄 Application Flow

1️⃣ User uploads source code file
2️⃣ Backend reads file content
3️⃣ Code is sent to AI model
4️⃣ Documentation is generated
5️⃣ Data is saved in database
6️⃣ User can download documentation as PDF

📌 API Endpoints
🔹 Upload Code File
POST /upload


Request:

Multipart file

Programming language (String)

Response:

Generated documentation (String)

🔹 Download Documentation as PDF
GET /download/{id}


Response:

PDF file download

🛡️ Validations Implemented

File type validation

Empty file validation

Exception handling

Proper HTTP status codes

Secure property configuration (ignored in Git)

⚙️ Setup Instructions
1️⃣ Clone the Repository
git clone <your-repo-url>
cd project-folder

2️⃣ Configure Database

Update:

src/main/resources/application.properties


Add:

spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password


⚠️ This file is ignored using .gitignore for security.

3️⃣ Add Groq API Key

Add inside application.properties:

groq.api.key=your_api_key

4️⃣ Run Application
mvn spring-boot:run


Server runs at:

http://localhost:8080
