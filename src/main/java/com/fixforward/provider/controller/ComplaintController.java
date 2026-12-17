package com.fixforward.provider.controller;

import com.fixforward.provider.dto.ComplaintCreateRequest;
import com.fixforward.provider.dto.ComplaintResponse;
import com.fixforward.provider.dto.ComplaintUpdateRequest;
import com.fixforward.provider.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/complaints")
public class ComplaintController {
    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<ComplaintResponse> create(
            Authentication authentication,
            @Valid @RequestBody ComplaintCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(complaintService.create(authentication.getName(), request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<ComplaintResponse> list() {
        return complaintService.list();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ComplaintResponse get(@PathVariable UUID id) {
        return complaintService.get(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ComplaintResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody ComplaintUpdateRequest request) {
        return complaintService.update(id, request);
    }
}
