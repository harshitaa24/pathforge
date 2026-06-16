package com.example.PathForge.gfg.dto;

public class TopicStatsDTO {

    private String topic;

    private int solvedCount;

    public TopicStatsDTO() {
    }

    public TopicStatsDTO(
            String topic,
            int solvedCount
    ) {

        this.topic =
                topic;

        this.solvedCount =
                solvedCount;
    }

    public String getTopic() {

        return topic;
    }

    public void setTopic(
            String topic
    ) {

        this.topic =
                topic;
    }

    public int getSolvedCount() {

        return solvedCount;
    }

    public void setSolvedCount(
            int solvedCount
    ) {

        this.solvedCount =
                solvedCount;
    }
}