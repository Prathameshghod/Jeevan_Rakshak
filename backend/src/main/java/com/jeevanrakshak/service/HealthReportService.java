package com.jeevanrakshak.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jeevanrakshak.dto.HealthReportDtos;
import com.jeevanrakshak.entity.HealthReport;
import com.jeevanrakshak.entity.User;
import com.jeevanrakshak.repository.HealthReportRepository;
import com.jeevanrakshak.security.UserPrincipal;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Service
public class HealthReportService {

    private final HealthReportRepository healthReportRepository;
    private final ObjectMapper objectMapper;

    public HealthReportService(HealthReportRepository healthReportRepository, ObjectMapper objectMapper) {
        this.healthReportRepository = healthReportRepository;
        this.objectMapper = objectMapper;
    }

    public HealthReportDtos.HealthReportResponse create(HealthReportDtos.HealthReportRequest request, UserPrincipal principal) {
        User user = principal.getUser();
        HealthReport report = new HealthReport();
        report.setUserId(user.getId());
        report.setUserEmail(user.getEmail());
        report.setVillageName(request.villageName());
        report.setPatientAgeGroup(request.patientAgeGroup());
        report.setReportedSymptoms(toJson(request.reportedSymptoms()));
        report.setConfirmedDisease(request.confirmedDisease());
        report.setReporterName(request.reporterName());
        report.setReporterContact(request.reporterContact());
        report.setReportDate(request.reportDate());
        report.setAdditionalNotes(request.additionalNotes());
        report.setSubmittedAt(Instant.now().toString());
        report.setSubmittedDate(DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.ENGLISH).format(Instant.now()));
        return toResponse(healthReportRepository.save(report));
    }

    public List<HealthReportDtos.HealthReportResponse> findAll(UserPrincipal principal) {
        User user = principal.getUser();
        List<HealthReport> reports;
        if ("admin".equals(user.getRole()) || "asha-worker".equals(user.getRole())) {
            if ("asha-worker".equals(user.getRole())) {
                reports = healthReportRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
            } else {
                reports = healthReportRepository.findAllByOrderByCreatedAtDesc();
            }
        } else {
            reports = healthReportRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
        }
        return reports.stream().map(this::toResponse).toList();
    }

    public List<HealthReportDtos.HealthReportResponse> findForAshaWorker(UserPrincipal principal) {
        return healthReportRepository.findByUserIdOrderByCreatedAtDesc(principal.getUserId())
                .stream().map(this::toResponse).toList();
    }

    private HealthReportDtos.HealthReportResponse toResponse(HealthReport r) {
        return new HealthReportDtos.HealthReportResponse(
                r.getId(),
                r.getUserId(),
                r.getUserEmail(),
                r.getVillageName(),
                r.getPatientAgeGroup(),
                fromJson(r.getReportedSymptoms()),
                r.getConfirmedDisease(),
                r.getReporterName(),
                r.getReporterContact(),
                r.getReportDate(),
                r.getAdditionalNotes(),
                r.getSubmittedAt(),
                r.getSubmittedDate()
        );
    }

    private String toJson(List<String> symptoms) {
        try {
            return objectMapper.writeValueAsString(symptoms != null ? symptoms : Collections.emptyList());
        } catch (JsonProcessingException e) {
            return "[]";
        }
    }

    private List<String> fromJson(String json) {
        if (json == null || json.isBlank()) return Collections.emptyList();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (JsonProcessingException e) {
            return Collections.emptyList();
        }
    }
}
