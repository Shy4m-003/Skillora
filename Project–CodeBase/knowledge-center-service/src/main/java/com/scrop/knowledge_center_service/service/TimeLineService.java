package com.scrop.knowledge_center_service.service;

import com.scrop.knowledge_center_service.model.timelines.CourseTimelineResponse;

public interface TimeLineService {
    CourseTimelineResponse getCourseTimeline(String courseId);
}
