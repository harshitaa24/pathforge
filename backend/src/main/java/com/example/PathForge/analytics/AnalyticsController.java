
package com.example.PathForge.analytics;

import com.example.PathForge.dto.UsernameRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
@CrossOrigin("*")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @Autowired
private AnalyticsPipeline analyticsPipeline;
    @PostMapping("/analyze")
    public AnalyticsResult analyze(
            @RequestBody UsernameRequest request) {

        return analyticsService.analyze(
                request.getEmail()
        );
    }


@PostMapping("/consistency")
public ConsistencyResult
consistency(
        @RequestBody
        UsernameRequest request) {

    return analyticsService
            .analyzeConsistency(
                    request.getEmail()
            );
}

@PostMapping("/readiness")
public ReadinessResult readiness(
        @RequestBody UsernameRequest request) {

    return analyticsService.calculateReadiness(
            request.getEmail()
    );
}

@PostMapping("/dashboard")
public DashboardAnalytics dashboard(
        @RequestBody UsernameRequest request) {

    return analyticsPipeline.buildDashboard(
            request.getEmail()
    );
}
}
