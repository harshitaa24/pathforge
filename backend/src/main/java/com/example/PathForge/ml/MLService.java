package com.example.PathForge.ml;

import com.example.PathForge.analytics.AnalyticsResult;
import com.example.PathForge.analytics.ConsistencyResult;
import com.example.PathForge.leetcode.ContestStats;
import com.example.PathForge.leetcode.LeetCodeStats;
import org.springframework.stereotype.Service;

@Service
public class MLService {

    public ProfileBadge predictProfile(
            AnalyticsResult analytics,
            ConsistencyResult consistency,
            ContestStats contest,
            LeetCodeStats stats) {

        int consistencyScore =
                consistency.getConsistencyScore();

        int contestRating =
                (int) contest.getContestRating();

        int hardSolved =
                stats.getHardSolved();

        int totalSolved =
                stats.getTotalSolved();

        int strongTopics =
                analytics.getStrongTopics()
                        .size();

        if(contestRating > 1600) {

            return new ProfileBadge(
                    "🏆 Contest Warrior",
                    "Strong contest performance"
            );
        }

        if(consistencyScore > 70
                && totalSolved > 100) {

            return new ProfileBadge(
                    "🔥 Consistent Grinder",
                    "Disciplined daily solver"
            );
        }

        if(strongTopics >= 5
                && hardSolved > 20) {

            return new ProfileBadge(
                    "⚡ Balanced Solver",
                    "Strong topic diversity"
            );
        }

        return new ProfileBadge(
                "🌱 Beginner Explorer",
                "Still building foundations"
        );
    }
}