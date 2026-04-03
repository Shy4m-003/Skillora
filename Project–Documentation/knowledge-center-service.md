---

## 4. KNOWLEDGE CENTER SERVICE

**Base URL:**  
http://localhost:8080  

---

## Purpose

The Knowledge Center Service manages **learning resources and content delivery structure**, including:

- Resource storage (videos, PDFs, articles, etc.)  
- Mapping resources to lessons and modules  
- Assessment metadata management  
- Course timeline and duration calculation  

It acts as the **content delivery and time intelligence layer** of the system.

---

## Core Functionalities

- Upload and manage learning resources  
- Attach resources to lessons  
- Map assessments to lessons and modules  
- Calculate course and module durations  
- Provide structured learning timelines  

---

## Key APIs

---

### 1. Resource Management

- **Upload Resource Content**  
  `POST /api/knowledge/resources/post-content`

- **Upload Assessment Metadata**  
  `POST /api/knowledge/resources/post-assessment`

- **Update Resource**  
  `PATCH /api/knowledge/resources/{tutorId}`

---

### 2. Lesson Resource Mapping

- **Attach Resource to Lesson**  
  `POST /api/knowledge/lessons`

- **Attach Assessment to Lesson**  
  `POST /api/knowledge/lessons/upload-assessments/{lessonId}/{assessmentId}`

---

### 3. Module Mapping

- **Map Assessment to Module**  
  `POST /api/knowledge/modules/map-assessment/{moduleId}/{assessmentId}`

---

### 4. Timeline & Duration

- **Get Course Timeline**  
  `GET /api/timeline/course/{courseId}`

- **Get Lesson Duration**  
  `GET /api/knowledge/lessons/{lessonId}/duration`

---

### 5. Deletion Operations

- **Delete Module**  
  `DELETE /api/knowledge/modules/{moduleId}`

- **Delete Module Assessment**  
  `DELETE /api/knowledge/modules/delete-assessment/{assessmentId}`

- **Delete Lesson Mapping (by Tutor)**  
  `DELETE /api/knowledge/lessons/{tutorId}`

- **Delete Lesson**  
  `DELETE /api/knowledge/lessons/{lessonId}`

- **Delete Lesson Assessment**  
  `DELETE /api/knowledge/lessons/delete-assessment/{assessmentId}`

---

## Important Design Observations

- Separates **content storage** from **content structure**  
- Uses flexible resource types:
  - VIDEO  
  - PDF  
  - DOCUMENT  
  - BLOG  
  - ARTICLE  
  - QUIZ  
  - ASSIGNMENT  

- Supports **dynamic mapping**:
  - Resource → Lesson  
  - Assessment → Lesson / Module  

- Maintains **time intelligence**:
  - Duration tracking  
  - Timeline generation  

---

## Data Model Highlights

- **Resource**
  - Stores content metadata (title, type, URL, duration)  

- **Lesson Mapping**
  - Links resources to lessons with order  

- **Assessment Metadata**
  - Tracks type and estimated duration  

- **Timeline Models**
  - CourseTimeline → ModuleTimeline → LessonTimeline  
  - Aggregates durations across hierarchy  

---

## Role in Overall System

- Works with:
  - content-service (structure reference)  
  - enrollment-microservice (progress tracking)  

- Provides:
  - Duration data  
  - Learning timeline  
  - Content-resource mapping  

- Acts as:

  **Content Delivery & Time Computation Engine**

---

## Summary

The Knowledge Center Service bridges raw content and structured learning by managing resources, mapping them into lessons and modules, and generating time-based learning insights for adaptive and guided education.