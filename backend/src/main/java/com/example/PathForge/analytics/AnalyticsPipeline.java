package com.example.PathForge.analytics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.PathForge.leetcode.ContestStats;
import com.example.PathForge.leetcode.LeetCodeService;
import com.example.PathForge.leetcode.LeetCodeStats;
import com.example.PathForge.leetcode.SubmissionCalendar;
import com.example.PathForge.ml.MLService;
import com.example.PathForge.ml.ProfileBadge;

@Component
public class AnalyticsPipeline {

    @Autowired
    private AnalyticsService analyticsService;

    @Autowired
private MLService mlService;

@Autowired
private LeetCodeService leetCodeService;

  
public DashboardAnalytics buildDashboard(String email) {

    AnalyticsResult topicAnalysis =
            analyticsService.analyze(email);

    ConsistencyResult consistency =
            analyticsService.analyzeConsistency(email);

    ReadinessResult readiness =
            analyticsService.calculateReadiness(email);

    ContestStats contest =
            leetCodeService.getContestStats(email);

    LeetCodeStats stats =
            leetCodeService.syncProfile(email);

    SubmissionCalendar calendar =
            leetCodeService.getSubmissionCalendar(email);

    ProfileBadge badge =
            mlService.predictProfile(
                    topicAnalysis,
                    consistency,
                    contest,
                    stats
            );

    return new DashboardAnalytics(
            topicAnalysis,
            consistency,
            readiness,
            badge,
            stats,
            contest,
            calendar
    );
}


}