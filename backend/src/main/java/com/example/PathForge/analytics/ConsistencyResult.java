
package com.example.PathForge.analytics;

public class ConsistencyResult {

    private int consistencyScore;
    private String status;

    public ConsistencyResult(
            int consistencyScore,
            String status) {

        this.consistencyScore =
                consistencyScore;

        this.status = status;
    }

    public int getConsistencyScore() {
        return consistencyScore;
    }

    public String getStatus() {
        return status;
    }
}
