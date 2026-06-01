package com.jeevanrakshak.controller;

import com.jeevanrakshak.dto.HealthReportDtos;
import com.jeevanrakshak.security.UserPrincipal;
import com.jeevanrakshak.service.HealthReportService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/health-reports")
public class HealthReportController {

    private final HealthReportService healthReportService;

    public HealthReportController(HealthReportService healthReportService) {
        this.healthReportService = healthReportService;
    }

    @GetMapping
    public List<HealthReportDtos.HealthReportResponse> list(@AuthenticationPrincipal UserPrincipal principal) {
        return healthReportService.findAll(principal);
    }

    @GetMapping("/mine")
    public List<HealthReportDtos.HealthReportResponse> mine(@AuthenticationPrincipal UserPrincipal principal) {
        return healthReportService.findForAshaWorker(principal);
    }

    @PostMapping
    public HealthReportDtos.HealthReportResponse create(
            @Valid @RequestBody HealthReportDtos.HealthReportRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return healthReportService.create(request, principal);
    }
}
