package com.jeevanrakshak.dto;

public record DashboardStatsResponse(
        long waterSaved,
        long activeSensors,
        long fraudsDetected,
        long leaksDetected,
        long reportedComplaints
) {}
