---

## 2. ENROLLMENT MICROSERVICE

**Base URL:**  
http://localhost:8083  

---

## Purpose

The Enrollment Microservice manages the **student learning lifecycle**, including:

- Course enrollment  
- Skill progress tracking  
- Module unlocking logic  
- Learning activity tracking  
- Streaming/session tracking  

It ensures controlled progression through learning pathways.

---

## Core Functionalities

- Enroll students into courses  
- Track skill-level progress  
- Unlock modules based on progression  
- Record lesson streaming activity  
- Track daily learning engagement  

---

## Key APIs

---

### 1. Enrollment Management

- **Enroll Course**  
  `POST /api/enrollment/enroll-course`

- **Get Enrolled Course by User**  
  `GET /api/enrollment/{userId}`

---

### 2. Module Progression

- **Unlock Next Module**  
  `POST /api/enrollment/unlock-next`

---

### 3. Skill Progress Tracking

- **Get Skill Progress**  
  `GET /api/skill-progress/{userId}/{skillId}`

- **Update Skill Progress**  
  `POST /api/skill-progress/{userId}/{skillId}?status=QUIZ_PENDING|QUIZ_COMPLETED|PATHWAY_ENROLLED|PATHWAY_COMPLETED`

---

### 4. Lesson Streaming / Telemetry

- **Record Lesson Stream Activity**  
  `POST /api/enrollment/stream`

---

### 5. Daily Learning Activity

- **Record Daily Activity**  
  `POST /api/enrollment/daily-activity`

---

## Important Design Observations

- Tracks **fine-grained learning progress** at skill level  
- Uses **status-based progression model**:
  - QUIZ_PENDING  
  - QUIZ_COMPLETED  
  - PATHWAY_ENROLLED  
  - PATHWAY_COMPLETED  

- Module access is **controlled via unlocking mechanism**  
- Captures **user behavior (telemetry)** through streaming and activity logs  

---

## Data Model Highlights

- **Enrollment**
  - Links student to course  
  - Generates unique enrollment ID  

- **SkillProgress**
  - Tracks progress per skill per user  
  - Maintains status transitions  

- **LessonStreamEvent**
  - Captures session duration and timestamps  

- **DailyLearningActivity**
  - Aggregates daily engagement  

---

## Role in Overall System

- Consumes content from:
  - content-service  

- Provides data to:
  - evaluation-microservice  
  - recommendation-service  

- Acts as:

  **Learning Progress Controller of the System**

---

## Summary

The Enrollment Microservice governs how users move through courses, ensuring structured progression, tracking engagement, and enabling adaptive learning through detailed activity and skill monitoring.