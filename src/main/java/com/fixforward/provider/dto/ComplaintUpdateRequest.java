package com.fixforward.provider.dto;

import com.fixforward.provider.domain.enums.ComplaintStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ComplaintUpdateRequest(
        @NotNull ComplaintStatus status,
        @Size(max = 10000) String resolution
) {}
