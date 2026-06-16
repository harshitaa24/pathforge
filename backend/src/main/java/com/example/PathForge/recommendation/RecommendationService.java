package com.example.PathForge.recommendation;

import com.example.PathForge.analytics
        .AnalyticsResult;

import com.example.PathForge.analytics
        .AnalyticsService;

import com.example.PathForge.gfg.service
        .GfgAnalysisService;

import com.example.PathForge.user
        .User;

import com.example.PathForge.user
        .UserRepository;

import org.springframework
        .beans.factory.annotation
        .Autowired;

import org.springframework
        .stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {

    @Autowired
    private AnalyticsService
            analyticsService;

    @Autowired
    private GfgAnalysisService
            gfgAnalysisService;

    @Autowired
    private UserRepository
            userRepository;

    @Autowired
    private RoadmapGenerator
            roadmapGenerator;

    public List<RoadmapPhase>
    generateRoadmap(
            String email
    ) {

        User user =
                userRepository
                        .findByEmail(
                                email
                        )
                        .orElseThrow(
                                () ->
                                        new RuntimeException(
                                                "User not found"
                                        )
                        );

        AnalyticsResult
                analytics;

        // ==================
        // GFG USER
        // ==================

        if(
            user
            .getPlatform()
            .equalsIgnoreCase(
                    "GFG"
            )
        ) {

            analytics =
                    gfgAnalysisService
                            .analyzeUser(
                                    email
                            )
                            .getAnalytics();
        }

        // ==================
        // LEETCODE USER
        // ==================

        else {

            analytics =
                    analyticsService
                            .analyze(
                                    email
                            );
        }

        return roadmapGenerator
                .generateRoadmap(
                        analytics
                );
    }
}