
package com.example.PathForge.analytics;

import com.example.PathForge.leetcode.SubmissionCalendar;
import org.springframework.stereotype.Component;

@Component
public class ConsistencyAnalyzer {

    public ConsistencyResult analyze(
            SubmissionCalendar calendar) {

        int activeDays =
                calendar.getActiveDays();

        int streak =
                calendar.getCurrentStreak();

        int activeDayScore =
                calculateActiveDayScore(
                        activeDays
                );

        int streakScore =
                calculateStreakScore(
                        streak
                );

        int finalScore =
                (int) (
                        activeDayScore * 0.6
                        +
                        streakScore * 0.4
                );

        String status =
                getStatus(finalScore);

        return new ConsistencyResult(
                finalScore,
                status
        );
    }

    private int calculateActiveDayScore(
            int activeDays) {

        if(activeDays <= 10) {
            return 20;
        }

        if(activeDays <= 30) {
            return 50;
        }

        if(activeDays <= 60) {
            return 75;
        }

        return 100;
    }

    private int calculateStreakScore(
            int streak) {

        if(streak <= 2) {
            return 20;
        }

        if(streak <= 7) {
            return 50;
        }

        if(streak <= 20) {
            return 80;
        }

        return 100;
    }

    private String getStatus(
            int score) {

        if(score < 40) {
            return "Inconsistent ⚠️";
        }

        if(score <= 70) {
            return "Improving 🟡";
        }

        return "Consistent 🔥";
    }
}
