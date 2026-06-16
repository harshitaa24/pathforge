
package com.example.PathForge.analytics;

import com.example.PathForge.leetcode.TopicStats;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WeakAreaDetector {

    public AnalyticsResult analyzeTopics(
            List<TopicStats> topics) {

        List<TopicInsight> weak =
                new ArrayList<>();

        List<TopicInsight> moderate =
                new ArrayList<>();

        List<TopicInsight> strong =
                new ArrayList<>();

        for(TopicStats topic :
                topics) {

            String topicName =
                    topic.getTopicName();

            int solved =
                    topic.getSolvedCount();

            int score =
                    calculateScore(
                            topicName,
                            solved
                    );

            String reason =
                    generateReason(
                            solved,
                            score
                    );

            TopicInsight insight =
                    new TopicInsight(
                            topicName,
                            solved,
                            score,
                            reason
                    );

            if(score < 40) {

                weak.add(insight);

            } else if(score <= 70) {

                moderate.add(insight);

            } else {

                strong.add(insight);
            }
        }

        return new AnalyticsResult(
                weak,
                moderate,
                strong
        );
    }

    public AnalyticsResult
analyzeGfgTopics(
        List<
                com.example
                        .PathForge
                        .gfg
                        .GfgTopicStats
                > topics
) {

    List<TopicInsight>
            weak =
            new ArrayList<>();

    List<TopicInsight>
            moderate =
            new ArrayList<>();

    List<TopicInsight>
            strong =
            new ArrayList<>();

    for(
            com.example
                    .PathForge
                    .gfg
                    .GfgTopicStats topic
            : topics
    ) {

        String topicName =
                topic
                        .getTopicName();

        int solved =
                topic
                        .getSolvedCount();

        int score =
                calculateScore(
                        topicName,
                        solved
                );

        String reason =
                generateReason(
                        solved,
                        score
                );

        TopicInsight insight =
                new TopicInsight(
                        topicName,
                        solved,
                        score,
                        reason
                );

        if(score < 40) {

            weak.add(
                    insight
            );

        } else if(
                score <= 70
        ) {

            moderate.add(
                    insight
            );

        } else {

            strong.add(
                    insight
            );
        }
    }

    return new AnalyticsResult(
            weak,
            moderate,
            strong
    );
}

    private int calculateScore(
            String topicName,
            int solved) {

        int baseScore;

        if(solved <= 5) {

            baseScore = 20;

        } else if(solved <= 15) {

            baseScore = 50;

        } else if(solved <= 30) {

            baseScore = 75;

        } else {

            baseScore = 90;
        }

        if(topicName.equals("Trie")
                || topicName.equals("Union Find")
                || topicName.equals("Segment Tree")
                || topicName.equals("Topological Sort")
                || topicName.equals("Shortest Path")) {

            baseScore += 10;
        }

        return Math.min(baseScore, 100);
    }

    private String generateReason(
            int solved,
            int score) {

        if(score < 40) {

            return "Very low practice";

        } else if(score <= 70) {

            return "Needs more consistency";

        }

        return "Good topic coverage";
    }

    
}
