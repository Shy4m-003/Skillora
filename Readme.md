# ADAPTIVE LEARNING MICRO SERVICES PROJECT

---

## PROJECT OVERVIEW

This project is a **Microservices-based Adaptive Learning Management System (LMS)** designed to provide personalized learning pathways using AI-based recommendations.

The system consists of **6 independent microservices** that communicate using REST APIs and Feign Clients, and are orchestrated through a frontend.

---

## PROJECT STRUCTURE

### 1_code/
Contains all backend microservices:

- content-service  
- enrollment-microservice  
- evaluation-microservice  
- knowledge-center-service  
- recommendation-service  
- userprofile-service  

### 2_documents/
Contains all project documentation:

- API_Documentation.md (All service APIs)  

### Root Folder

- Local_Setup_And_Execution_Guide.txt (Setup & Run Instructions)  
- README.md  

---

## TECHNOLOGIES USED

- Java 21  
- Spring Boot  
- Spring Cloud (OpenFeign)  
- MySQL (XAMPP)  
- MongoDB (if applicable)  
- Maven  
- Swagger (API Testing)  

---

## HOW TO RUN THE PROJECT

1. Follow the setup and execution guide in the root folder:  
   **Local_Setup_And_Execution_Guide.txt**

2. Start all 6 microservices on different ports  

3. Once all services are running, open frontend:  

   https://skilloraby108.lovable.app  

---

## IMPORTANT NOTES

- Do NOT change API endpoints or controller mappings  
- Ensure all services run on correct ports  
- Update database credentials locally  
- All services must run simultaneously  

---

## FINAL OUTPUT

After successful setup:

- Backend services run locally  
- Frontend connects successfully  
- Full LMS system works with personalized adaptive learning flow  

---

## END