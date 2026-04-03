package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.content.Domain;
import com.scrop.edwix.content_service.model.course.DomainCreateRequest;

import java.util.List;

public interface DomainService {
    Domain createDomain(DomainCreateRequest request);
    List<Domain> getAllDomains();
    Domain fetchDomain(String id);
}
