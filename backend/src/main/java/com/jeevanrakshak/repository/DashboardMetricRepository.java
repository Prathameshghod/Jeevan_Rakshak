package com.jeevanrakshak.repository;

import com.jeevanrakshak.entity.DashboardMetric;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DashboardMetricRepository extends JpaRepository<DashboardMetric, String> {
}
