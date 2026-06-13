
package com.example.PathForge.analytics;

import com.example.PathForge.leetcode.ContestStats;
import com.example.PathForge.leetcode.LeetCodeStats;
import com.example.PathForge.leetcode.SubmissionCalendar;
import com.example.PathForge.ml.ProfileBadge;

public class DashboardAnalytics {

    private AnalyticsResult topicAnalysis;
    private ConsistencyResult consistency;
    private ReadinessResult readiness;
    private ProfileBadge profileBadge;

    private LeetCodeStats leetCodeStats;
    private ContestStats contestStats;
    private SubmissionCalendar calendar;

    public DashboardAnalytics(
            AnalyticsResult topicAnalysis,
            ConsistencyResult consistency,
            ReadinessResult readiness,
            ProfileBadge profileBadge,
            LeetCodeStats leetCodeStats,
            ContestStats contestStats,
            SubmissionCalendar calendar) {

        this.topicAnalysis = topicAnalysis;
        this.consistency = consistency;
        this.readiness = readiness;
        this.profileBadge = profileBadge;
        this.leetCodeStats = leetCodeStats;
        this.contestStats = contestStats;
        this.calendar = calendar;
    }

    public AnalyticsResult getTopicAnalysis() {
        return topicAnalysis;
    }

    public ConsistencyResult getConsistency() {
        return consistency;
    }

    public ReadinessResult getReadiness() {
        return readiness;
    }

    public ProfileBadge getProfileBadge() {
        return profileBadge;
    }

    public LeetCodeStats getLeetCodeStats() {
        return leetCodeStats;
    }

    public ContestStats getContestStats() {
        return contestStats;
    }

    public SubmissionCalendar getCalendar() {
        return calendar;
    }
}

