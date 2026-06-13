package com.example.PathForge.leetcode;

public class LeetCodeStats {

    private String username;
    private int easySolved;
    private int mediumSolved;
    private int hardSolved;
    private int totalSolved;
    private int ranking;
    private double acceptanceRate;

    public LeetCodeStats() {
    }

    public LeetCodeStats(
            String username,
            int easySolved,
            int mediumSolved,
            int hardSolved,
            int totalSolved,
            int ranking,double acceptanceRate) {

        this.username = username;
        this.easySolved = easySolved;
        this.mediumSolved = mediumSolved;
        this.hardSolved = hardSolved;
        this.totalSolved = totalSolved;
        this.ranking = ranking;
        this.acceptanceRate =
            acceptanceRate;
    }

    public String getUsername() {
        return username;
    }

    public int getEasySolved() {
        return easySolved;
    }

    public int getMediumSolved() {
        return mediumSolved;
    }

    public int getHardSolved() {
        return hardSolved;
    }

    public int getTotalSolved() {
        return totalSolved;
    }

    public int getRanking() {
        return ranking;
    }
    public double getAcceptanceRate() {
    return acceptanceRate;
}
}