package com.jeevanrakshak.dto;

import jakarta.validation.constraints.NotBlank;

public final class ComplaintDtos {

    private ComplaintDtos() {}

    public record ComplaintRequest(
            @NotBlank String name,
            String phone,
            @NotBlank String zone,
            @NotBlank String address,
            @NotBlank String type,
            @NotBlank String description,
            String userUrgency,
            String priority,
            String imageUrl
    ) {}

    public record ComplaintUpdateRequest(
            String status,
            String adminNotes
    ) {}

    public record ComplaintResponse(
            Long id,
            String firebaseKey,
            String complaintId,
            Long userId,
            String userEmail,
            String name,
            String phone,
            String zone,
            String address,
            String type,
            String description,
            String userUrgency,
            String priority,
            String imageUrl,
            String status,
            String adminNotes,
            String date,
            Long createdAt,
            String lastUpdated,
            String updatedBy
    ) {}
}
