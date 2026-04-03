---

## 3. EVALUATION MICROSERVICE

**Base URL:**  
http://localhost:8084  

---

## Purpose

The Evaluation Microservice is responsible for assessing student performance through:

- Skill-based quizzes  
- Course/module-level quizzes  
- Score calculation and evaluation  
- Performance tracking  

It acts as the **assessment engine** of the system.

---

## Core Functionalities

- Evaluate skill quizzes and assign levels  
- Evaluate course/module quizzes  
- Calculate marks, percentage, and pass status  
- Track quiz performance per user  
- Provide module-level evaluation summaries  

---

## Key APIs

---

### 1. Skill Quiz Evaluation

- **Submit Skill Quiz**  
  `POST /api/skill-quiz/submit`

- **Get User Skill Quiz Progress**  
  `GET /api/skill-quiz/user/{userId}`

---

### 2. Course Quiz Evaluation

- **Submit Course Quiz**  
  `POST /api/evaluation/submit`

---

### 3. Module-Level Evaluation

- **Get Module Result**  
  `GET /api/evaluation/module-result?enrollmentId={id}&moduleId={moduleId}`

---

## Important Design Observations

- Separates **skill-level evaluation** from **course-level evaluation**  
- Uses structured answer submission format (questionId + selectedOption)  
- Supports **level classification**:
  - BEGINNER  
  - INTERMEDIATE  
  - ADVANCED  

- Provides both:
  - Individual quiz results  
  - Aggregated module performance  

---

## Data Model Highlights

- **SkillQuizSubmission**
  - Contains answers mapped to questions  
  - Evaluates skill proficiency level  

- **QuizSubmission**
  - Linked with enrollment ID  
  - Returns marks, percentage, and pass status  

- **SkillQuizMarks**
  - Stores evaluated level and marks per skill  

- **ModuleQuizResult**
  - Indicates:
    - Completion status  
    - Aggregate performance  

---

## Role in Overall System

- Consumes:
  - Quiz data from content-service  

- Interacts with:
  - enrollment-microservice (progress updates)  
  - recommendation-service (performance-based suggestions)  

- Acts as:

  **Performance Evaluation Engine**

---

## Summary

The Evaluation Microservice analyzes learner performance through quizzes and assessments, assigning skill levels, calculating results, and enabling data-driven learning progression within the system.