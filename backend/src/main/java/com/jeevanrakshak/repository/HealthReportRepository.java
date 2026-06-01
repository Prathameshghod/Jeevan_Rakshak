package com.jeevanrakshak.repository;

import com.jeevanrakshak.entity.HealthReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HealthReportRepository extends JpaRepository<HealthReport, Long> {
    List<HealthReport> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<HealthReport> findAllByOrderByCreatedAtDesc();
}
