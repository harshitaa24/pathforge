
package com.example.PathForge.analytics;

public class TopicInsight {

    private String topicName;
    private int solvedCount;
    private int score;
    private String reason;

    public TopicInsight(
            String topicName,
            int solvedCount,
            int score,
            String reason) {

        this.topicName =
                topicName;

        this.solvedCount =
                solvedCount;

        this.score =
                score;

        this.reason =
                reason;
    }

    public String getTopicName() {
        return topicName;
    }

    public int getSolvedCount() {
        return solvedCount;
    }

    public int getScore() {
        return score;
    }

    public String getReason() {
        return reason;
    }
}

