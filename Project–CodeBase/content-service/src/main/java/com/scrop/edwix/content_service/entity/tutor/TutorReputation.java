package com.scrop.edwix.content_service.entity.tutor;

import lombok.Data;

@Data
public class TutorReputation {
    private double score; // 0.0 to 100.0
    private int totalCourses;
    private int totalEnrollments;
    private int totalRatings;
    private double averageRating;

    // avoid manipulation
    private double trustFactor;
}
