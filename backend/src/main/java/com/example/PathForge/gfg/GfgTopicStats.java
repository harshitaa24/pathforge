package com.example.PathForge.gfg;

public class GfgTopicStats {

    private String topicName;

    private int solvedCount;

    public GfgTopicStats(
            String topicName,
            int solvedCount
    ) {

        this.topicName =
                topicName;

        this.solvedCount =
                solvedCount;
    }

    public String getTopicName() {

        return topicName;
    }

    public int getSolvedCount() {

        return solvedCount;
    }
}