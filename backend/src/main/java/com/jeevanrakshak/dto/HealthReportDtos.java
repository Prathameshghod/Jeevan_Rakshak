package com.jeevanrakshak.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public final class HealthReportDtos {

    private HealthReportDtos() {}

    public record HealthReportRequest(
            @NotBlank String villageName,
            @NotBlank String patientAgeGroup,
            List<String> reportedSymptoms,
            String confirmedDisease,
            @NotBlank String reporterName,
            @NotBlank String reporterContact,
            String reportDate,
            String additionalNotes
    ) {}

    public record HealthReportResponse(
            Long id,
            Long userId,
            String userEmail,
            String villageName,
            String patientAgeGroup,
            List<String> reportedSymptoms,
            String confirmedDisease,
            String reporterName,
            String reporterContact,
            String reportDate,
            String additionalNotes,
            String submittedAt,
            String submittedDate
    ) {}
}
