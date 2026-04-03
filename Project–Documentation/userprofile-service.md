---

## 6. USER PROFILE SERVICE

**Base URL:**  
http://localhost:8081  

---

## Purpose

The User Profile Service manages **user identity, authentication, and personalization data**, including:

- User registration and login  
- Profile management  
- Credential updates  
- Learning preferences and onboarding context  

It acts as the **entry point and identity layer** of the system.

---

## Core Functionalities

- User authentication (signup & login)  
- Profile creation and updates  
- Credential management (email/password)  
- Learning context and onboarding tracking  
- Account deletion  

---

## Key APIs

---

### 1. Authentication

- **Sign Up**  
  `POST /api/v1/user-auth/sign-up`

- **Login**  
  `POST /api/v1/user-auth/login`

---

### 2. Profile Management

- **Create / Update Profile**  
  `POST /api/v1/user-profile/post/{id}`

- **Fetch User Profile**  
  `GET /api/v1/user-profile/fetch-profile/{id}`

- **Fetch Email**  
  `GET /api/v1/user-profile/fetch-email/{id}`

---

### 3. Credential Management

- **Change Password**  
  `PATCH /api/v1/user-auth/change-password/{id}`

- **Change Email**  
  `PATCH /api/v1/user-auth/change-emailId/{id}`

---

### 4. Learning Context (Onboarding)

- **Save / Update Learning Context**  
  `POST /api/v1/LearningContext/post`

---

### 5. Account Management

- **Delete Account**  
  `DELETE /api/v1/user-auth/delete-account/{id}`

---

## Important Design Observations

- Separates **authentication** from **profile data**  
- Supports **learning personalization through context**  
- Tracks onboarding progression:
  - STARTED  
  - PREFERENCES_FILLED  
  - SKILLS_ADDED  
  - DOMAIN_SELECTED  

- Captures user preferences:
  - Learning mode (VIDEO, TEXT, etc.)  
  - Learning pace  
  - Difficulty preference  

---

## Data Model Highlights

- **UserProfile**
  - Basic user details (name, institution, profile image)  

- **Authentication Models**
  - Login and signup credentials  

- **LearningContext**
  - Stores:
    - Learning preferences  
    - Selected skills  
    - Selected domains  
    - Onboarding progress  

---

## Role in Overall System

- Provides user data to:
  - recommendation-service  
  - enrollment-microservice  

- Drives:
  - Personalized recommendations  
  - Adaptive learning paths  

- Acts as:

  **User Identity & Personalization Engine**

---

## Summary

The User Profile Service forms the foundation of user interaction by managing identity, authentication, and personalized learning preferences, enabling the system to deliver adaptive and user-centric learning experiences.