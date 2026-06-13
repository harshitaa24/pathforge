package com.example.PathForge.leetcode;

import java.util.Map;

public class SubmissionCalendar {

    private int activeDays;
    private int currentStreak;
    private Map<String, Integer> submissions;

    public SubmissionCalendar(
            int activeDays,
            int currentStreak,
            Map<String, Integer> submissions) {

        this.activeDays = activeDays;
        this.currentStreak = currentStreak;
        this.submissions = submissions;
    }

    public int getActiveDays() {
        return activeDays;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public Map<String, Integer> getSubmissions() {
        return submissions;
    }
}