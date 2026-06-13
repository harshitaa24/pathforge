package com.example.PathForge.leetcode;

public class TopicStats {

    private String topicName;
    private int solvedCount;

    public TopicStats() {
    }

    public TopicStats(
            String topicName,
            int solvedCount) {

        this.topicName = topicName;
        this.solvedCount = solvedCount;
    }

    public String getTopicName() {
        return topicName;
    }

    public int getSolvedCount() {
        return solvedCount;
    }
}