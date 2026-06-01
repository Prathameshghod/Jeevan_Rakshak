package com.jeevanrakshak.service;

import com.jeevanrakshak.dto.DashboardStatsResponse;
import com.jeevanrakshak.entity.DashboardMetric;
import com.jeevanrakshak.repository.ComplaintRepository;
import com.jeevanrakshak.repository.DashboardMetricRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final DashboardMetricRepository metricRepository;
    private final ComplaintRepository complaintRepository;

    public DashboardService(DashboardMetricRepository metricRepository, ComplaintRepository complaintRepository) {
        this.metricRepository = metricRepository;
        this.complaintRepository = complaintRepository;
    }

    public DashboardStatsResponse getStats() {
        long complaints = complaintRepository.count();
        return new DashboardStatsResponse(
                getMetric("waterSaved", 1250000L),
                getMetric("activeSensors", 512L),
                getMetric("fraudsDetected", 23L),
                getMetric("leaksDetected", 87L),
                complaints > 0 ? complaints : getMetric("reportedComplaints", 156L)
        );
    }

    private long getMetric(String key, long defaultValue) {
        return metricRepository.findById(key)
                .map(DashboardMetric::getMetricValue)
                .orElse(defaultValue);
    }
}
