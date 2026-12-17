package com.fixforward.provider.service;

import com.fixforward.provider.domain.entity.Complaint;
import com.fixforward.provider.dto.ComplaintCreateRequest;
import com.fixforward.provider.dto.ComplaintResponse;
import com.fixforward.provider.dto.ComplaintUpdateRequest;
import com.fixforward.provider.repository.ComplaintRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class ComplaintService {
    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    public ComplaintResponse create(String customerId, ComplaintCreateRequest request) {
        Complaint complaint = new Complaint(
                customerId,
                request.subject().trim(),
                request.description().trim(),
                request.relatedBookingId() == null ? null : request.relatedBookingId().trim());
        return toResponse(complaintRepository.save(complaint));
    }

    public List<ComplaintResponse> list() {
        return complaintRepository.findAll().stream().map(this::toResponse).toList();
    }

    public ComplaintResponse get(UUID id) {
        return toResponse(find(id));
    }

    public ComplaintResponse update(UUID id, ComplaintUpdateRequest request) {
        Complaint complaint = find(id);
        complaint.setStatus(request.status());
        complaint.setResolution(request.resolution() == null ? null : request.resolution().trim());
        return toResponse(complaintRepository.save(complaint));
    }

    private Complaint find(UUID id) {
        return complaintRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));
    }

    private ComplaintResponse toResponse(Complaint complaint) {
        return new ComplaintResponse(
                complaint.getId(),
                complaint.getCustomerId(),
                complaint.getSubject(),
                complaint.getDescription(),
                complaint.getRelatedBookingId(),
                complaint.getStatus(),
                complaint.getResolution(),
                complaint.getCreatedAt(),
                complaint.getUpdatedAt());
    }
}
