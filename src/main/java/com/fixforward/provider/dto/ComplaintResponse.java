package com.fixforward.provider.dto;

import com.fixforward.provider.domain.enums.ComplaintStatus;

import java.time.Instant;
import java.util.UUID;

public record ComplaintResponse(
        UUID id,
        String customerId,
        String subject,
        String description,
        String relatedBookingId,
        ComplaintStatus status,
        String resolution,
        Instant createdAt,
        Instant updatedAt
) {}
