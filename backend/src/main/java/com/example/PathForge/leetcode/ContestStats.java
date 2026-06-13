package com.example.PathForge.leetcode;

public class ContestStats {

    private double contestRating;
    private int contestsAttended;
    private int globalRanking;
    private double topPercentage;

    public ContestStats(
            double contestRating,
            int contestsAttended,
            int globalRanking,
            double topPercentage) {

        this.contestRating =
                contestRating;

        this.contestsAttended =
                contestsAttended;

        this.globalRanking =
                globalRanking;

        this.topPercentage =
                topPercentage;
    }

    public double getContestRating() {
        return contestRating;
    }

    public int getContestsAttended() {
        return contestsAttended;
    }

    public int getGlobalRanking() {
        return globalRanking;
    }

    public double getTopPercentage() {
        return topPercentage;
    }
}