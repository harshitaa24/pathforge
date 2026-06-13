
package com.example.PathForge.recommendation;

import com.example.PathForge.analytics.AnalyticsResult;
import com.example.PathForge.analytics.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {

    @Autowired
    private AnalyticsService
            analyticsService;

    @Autowired
    private RoadmapGenerator
            roadmapGenerator;

    public List<RoadmapPhase>
    generateRoadmap(
            String email) {

        AnalyticsResult analytics =
                analyticsService
                        .analyze(email);

        return roadmapGenerator
                .generateRoadmap(
                        analytics
                );
    }
}
