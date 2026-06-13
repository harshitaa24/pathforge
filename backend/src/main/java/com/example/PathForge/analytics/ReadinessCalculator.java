package com.example.PathForge.analytics;

import com.example.PathForge.leetcode.ContestStats;
import com.example.PathForge.leetcode.LeetCodeStats;
import org.springframework.stereotype.Component;

@Component
public class ReadinessCalculator {

    public ReadinessResult calculate(
            AnalyticsResult analytics,
            ConsistencyResult consistency,
            ContestStats contest,
            LeetCodeStats stats) {

        int topicScore = calculateTopicScore(analytics);

        int consistencyScore =
                consistency.getConsistencyScore();

        int contestScore =
                calculateContestScore(contest);

        int difficultyScore =
                calculateDifficultyScore(stats);

        int finalScore =
                (int) (
                        topicScore * 0.35
                        +
                        consistencyScore * 0.25
                        +
                        contestScore * 0.20
                        +
                        difficultyScore * 0.20
                );

        return new ReadinessResult(
                finalScore,
                getStatus(finalScore)
        );
    }

    private int calculateTopicScore(
            AnalyticsResult analytics) {

        int strong =
                analytics.getStrongTopics().size();

        int moderate =
                analytics.getModerateTopics().size();

        int weak =
                analytics.getWeakTopics().size();

        int total =
                strong + moderate + weak;

        if(total == 0) return 0;

        double score =
                (
                    strong * 100
                    +
                    moderate * 60
                    +
                    weak * 20
                ) / (double) total;

        return (int) score;
    }

    private int calculateContestScore(
            ContestStats contest) {

        double rating =
                contest.getContestRating();

        if(rating == 0) {
            return 20;
        }

        if(rating < 1400) {
            return 40;
        }

        if(rating < 1700) {
            return 70;
        }

        return 90;
    }

    private int calculateDifficultyScore(
            LeetCodeStats stats) {

        int easy =
                stats.getEasySolved();

        int medium =
                stats.getMediumSolved();

        int hard =
                stats.getHardSolved();

        int total =
                easy + medium + hard;

        if(total == 0) {
            return 0;
        }

        double mediumRatio =
                (medium * 100.0)
                        / total;

        double hardRatio =
                (hard * 100.0)
                        / total;

        if(mediumRatio > 35
                && hardRatio > 10) {

            return 90;
        }

        if(mediumRatio > 20) {
            return 70;
        }

        return 40;
    }

    private String getStatus(
            int score) {

        if(score < 40) {
            return "Beginner 🔴";
        }

        if(score <= 70) {
            return "Developing 🟡";
        }

        return "Interview Ready 🔥";
    }
}