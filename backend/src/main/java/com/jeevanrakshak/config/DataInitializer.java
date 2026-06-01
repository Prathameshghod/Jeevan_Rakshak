package com.jeevanrakshak.config;

import com.jeevanrakshak.entity.DashboardMetric;
import com.jeevanrakshak.entity.User;
import com.jeevanrakshak.repository.DashboardMetricRepository;
import com.jeevanrakshak.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DashboardMetricRepository metricRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            UserRepository userRepository,
            DashboardMetricRepository metricRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.metricRepository = metricRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedUser("admin@nagpur.gov.in", "Admin User", "admin", "zone1", "Admin@123");
        seedUser("asha@nagpur.gov.in", "ASHA Worker", "asha-worker", "zone1", "Asha@123");
        seedUser("citizen@example.com", "Citizen User", "user", "zone2", "User@123");

        seedMetric("waterSaved", 1250000L);
        seedMetric("activeSensors", 512L);
        seedMetric("fraudsDetected", 23L);
        seedMetric("leaksDetected", 87L);
        seedMetric("reportedComplaints", 156L);
    }

    private void seedUser(String email, String name, String role, String zone, String password) {
        if (!userRepository.existsByEmail(email)) {
            User user = new User();
            user.setEmail(email);
            user.setName(name);
            user.setRole(role);
            user.setZone(zone);
            user.setPasswordHash(passwordEncoder.encode(password));
            userRepository.save(user);
        }
    }

    private void seedMetric(String key, long value) {
        if (!metricRepository.existsById(key)) {
            DashboardMetric metric = new DashboardMetric();
            metric.setMetricKey(key);
            metric.setMetricValue(value);
            metricRepository.save(metric);
        }
    }
}
