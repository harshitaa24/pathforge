package com.example.PathForge.gfg.dto;

import java.util.List;
import java.util.Map;
import java.util.List;

import com.example.PathForge.analytics.AnalyticsResult;
import com.example.PathForge.gfg.dto.TopicStatsDTO;
import com.example.PathForge.analytics.AnalyticsResult;
public class GfgAnalysisResponseDTO {

    private int easy;
    private int medium;
    private int hard;
    private int basic;
    private int total;
    private int currentStreak;
    private String primaryLanguage;
    private int consistencyScore;
    private int readinessScore;

    private AnalyticsResult analytics;


    private List<TopicStatsDTO>
            topicStats;

    private List<Map<String, String>>
            solvedProblems;

    private Map<String, Integer>
            activity;

    public int getEasy() {
        return easy;
    }

    public void setEasy(int easy) {
        this.easy = easy;
    }

    public int getMedium() {
        return medium;
    }

    public void setMedium(int medium) {
        this.medium = medium;
    }

    public int
getReadinessScore() {

    return readinessScore;
}

public void
setReadinessScore(
        int readinessScore
) {

    this.readinessScore =
            readinessScore;
}

    public int getHard() {
        return hard;
    }

    public void setHard(int hard) {
        this.hard = hard;
    }

    public int getBasic() {
        return basic;
    }

    public void setBasic(int basic) {
        this.basic = basic;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public AnalyticsResult getAnalytics() {

    return analytics;
}

public void setAnalytics(AnalyticsResult analytics) {

    this.analytics = analytics;
}

public int
getConsistencyScore() {

    return consistencyScore;
}

public void
setConsistencyScore(
        int consistencyScore
) {

    this.consistencyScore =
            consistencyScore;
}

    public List<Map<String, String>>
    getSolvedProblems() {

        return solvedProblems;
    }

    public void setSolvedProblems(
            List<Map<String, String>>
                    solvedProblems
    ) {

        this.solvedProblems =
                solvedProblems;
    }

    public Map<String, Integer>
    getActivity() {

        return activity;
    }

    public void setActivity(
            Map<String, Integer>
                    activity
    ) {

        this.activity =
                activity;
    }

    public int getCurrentStreak() {
    return currentStreak;
    }

    public void setCurrentStreak(
            int currentStreak
    ) {
        this.currentStreak =
                currentStreak;
    }

            public String
        getPrimaryLanguage() {

            return primaryLanguage;
        }

        public void
        setPrimaryLanguage(
                String primaryLanguage
        ) {

            this.primaryLanguage =
                    primaryLanguage;
        }

        public List<TopicStatsDTO>
getTopicStats() {

    return topicStats;
}

public void setTopicStats(
        List<TopicStatsDTO>
                topicStats
) {

    this.topicStats =
            topicStats;
}
}