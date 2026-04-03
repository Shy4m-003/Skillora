---

## 5. RECOMMENDATION SERVICE

**Base URL:**  
http://localhost:8085  

---

## Purpose

The Recommendation Service provides **personalized learning suggestions** based on:

- User skills  
- Learning progress  
- Course performance data  

It acts as the **intelligence layer** of the system, enabling adaptive learning pathways.

---

## Core Functionalities

- Recommend domains based on selected skills  
- Recommend courses based on user profile and activity  
- Rank courses using scoring mechanisms  
- Support personalized learning paths  

---

## Key APIs

---

### 1. Domain Recommendation

- **Recommend Domains Based on Skills**  
  `POST /recommend/domains`

---

### 2. Course Recommendation

- **Recommend Courses for User**  
  `GET /recommend/courses/{userId}`

---

## Important Design Observations

- Accepts **skill-based input** for domain recommendation  
- Uses **scoring system** to rank domains and courses  
- Generates **personalized outputs** per user  
- Integrates with learning progress and performance data  

---

## Data Model Highlights

- **SkillSelectionRequestDTO**
  - Contains selected skill IDs  

- **RecommendedDomainDTO**
  - Domain with relevance score  

- **RecommendedCoursesDTO**
  - Includes:
    - Course metadata  
    - Modules  
    - Final ranking score  

---

## Role in Overall System

- Consumes data from:
  - enrollment-microservice (progress)  
  - evaluation-microservice (performance)  
  - content-service (course data)  

- Provides:
  - Personalized domain suggestions  
  - Adaptive course recommendations  

- Acts as:

  **AI-Based Recommendation Engine**

---

## Summary

The Recommendation Service enhances the LMS by delivering personalized learning experiences through intelligent domain and course suggestions, enabling adaptive and student-centric education pathways.