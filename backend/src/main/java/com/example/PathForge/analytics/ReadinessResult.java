package com.example.PathForge.analytics;

public class ReadinessResult {

    private int readinessScore;
    private String status;

    public ReadinessResult(int readinessScore, String status) {
        this.readinessScore = readinessScore;
        this.status = status;
    }

    public int getReadinessScore() {
        return readinessScore;
    }

    public String getStatus() {
        return status;
    }
}