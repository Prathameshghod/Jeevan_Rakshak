package com.jeevanrakshak.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dashboard_metrics")
public class DashboardMetric {

    @Id
    @Column(nullable = false)
    private String metricKey;

    @Column(nullable = false)
    private Long metricValue;

    public String getMetricKey() { return metricKey; }
    public void setMetricKey(String metricKey) { this.metricKey = metricKey; }
    public Long getMetricValue() { return metricValue; }
    public void setMetricValue(Long metricValue) { this.metricValue = metricValue; }
}
