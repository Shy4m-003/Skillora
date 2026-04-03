# MICROSERVICE API DOCUMENTATION

---

## 1. CONTENT SERVICE

**Base URL:**  
http://localhost:8082  

---

## Purpose

The Content Service is responsible for managing the complete course structure including:

- Courses  
- Modules  
- Lessons  
- Quizzes  
- Assignments  
- Domains and Skills  

It acts as the **core academic content provider** in the system.

---

## Core Functionalities

- Course creation and updates  
- Module structuring and ordering  
- Lesson management (including bulk operations)  
- Quiz and assignment handling  
- Domain and skill management  
- Course recommendations (basic level-based)  

---

## Key APIs

---

### 1. Course Management

- **Create Course**  
  `POST /api/courses/post`

- **Update Course**  
  `PATCH /api/courses/patch/{courseId}/{tutorId}`

- **Get Course**  
  `GET /api/courses/{courseId}`

---

### 2. Module Management

- **Reorder Modules**  
  `PUT /api/courses/{courseId}/modules/order/{tutorId}`

- **Get Module Order**  
  `GET /api/courses/module-order/{courseId}`

---

### 3. Lesson Management

- **Create Lessons (Bulk)**  
  `POST /api/lessons/post/bulk/{tutorId}`

- **Update Lesson**  
  `PATCH /api/lessons/patch/{lessonId}/{tutorId}`

- **Get Lesson**  
  `GET /api/lessons/{lessonId}`

- **Reorder Lessons**  
  `PUT /api/lessons/{courseId}/modules/{moduleId}/lessons/reorder`

---

### 4. Quiz Management

- **Add Quiz**  
  `POST /api/courses/{tutorId}/quizzes`

- **Update Quiz (ADD / UPDATE / REMOVE)**  
  `PATCH /api/courses/{tutorId}/quizzes`

- **Get Quiz**  
  `GET /api/courses/assessments/quiz/{quizId}`

- **Get Quizzes by Module**  
  `GET /api/courses/assessments/module/{moduleId}`

---

### 5. Assignment Management

- **Add Assignment**  
  `POST /api/courses/{tutorId}/assignments`

- **Update Assignment**  
  `PATCH /api/courses/{tutorId}/assignments`

---

### 6. Domain Management

- **Create Domain**  
  `POST /api/domains`

- **Get All Domains**  
  `GET /api/domains`

- **Get Domain by ID**  
  `GET /api/domains/{domainId}`

---

### 7. Skill Management

- **Create Skill**  
  `POST /api/skills`

- **Get Skills**  
  `GET /api/skills`

- **Get Skill by ID**  
  `GET /api/skills/{skillId}`

---

### 8. Skill Quiz

- **Add Skill Quiz**  
  `POST /api/skills/add-quiz`

- **Get Quiz by Skill**  
  `GET /api/skills/quiz/{skillId}`

- **Get Quiz Answers**  
  `GET /api/skills/quiz-answers/{quizId}`

---

### 9. Course Recommendation (Basic)

- **Get Courses by Difficulty Level**  
  `GET /api/courses/recommendations?level=EASY|MEDIUM|DIFFICULT`

---

## Important Design Observations

- Uses **patch-based updates** instead of full object replacement  
- Course acts as an **aggregate root**  
- Modules are embedded and reordered dynamically  
- Lessons, quizzes, and assignments are linked via IDs  
- Supports structured hierarchy:

  **Course → Module → Lesson**

---

## Data Model Highlights

- **CourseEntity**
  - Contains modules, ranking, and performance stats  

- **ModuleEntity**
  - Holds references to lessons, quizzes, assignments  

- **LessonEntity**
  - Supports external resources (links, materials)  

- **Quiz & Assignment**
  - Modular and dynamically attachable  

---

## Role in Overall System

- Provides content to:
  - enrollment-microservice  
  - evaluation-microservice  
  - recommendation-service  

- Acts as:

  **Single Source of Truth for Learning Content**

---

## Summary

The Content Service is the backbone of the LMS, enabling dynamic course composition, structured learning paths, and modular content delivery.