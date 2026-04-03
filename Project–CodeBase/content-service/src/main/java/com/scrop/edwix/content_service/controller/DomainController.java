package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.content.Domain;
import com.scrop.edwix.content_service.model.course.DomainCreateRequest;
import com.scrop.edwix.content_service.service.DomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/domains")
@RequiredArgsConstructor
public class DomainController {

    private final DomainService domainService;

    @PostMapping
    public ResponseEntity<Domain> createDomain(@RequestBody DomainCreateRequest request) {

        Domain domain = domainService.createDomain(request);

        return ResponseEntity.ok(domain);
    }

    @GetMapping
    public ResponseEntity<List<Domain>> getAllDomains() {
        return ResponseEntity.ok(domainService.getAllDomains());
    }

    @GetMapping("/{domainId}")
    public ResponseEntity<Domain> fetchDomain(@PathVariable String domainId){
        return ResponseEntity.ok(domainService.fetchDomain(domainId));
    }
}
