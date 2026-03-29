package com.litmus7.Streakify.dto;

public class StreakResponse {

    private int currentStreak;
    private int longestStreak;
    private String habitName;

    public StreakResponse() {}

    public StreakResponse(int currentStreak, int longestStreak) {
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
    }


    // Existing getters/setters
    public int getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(int currentStreak) {
        this.currentStreak = currentStreak;
    }

    public int getLongestStreak() {
        return longestStreak;
    }

    public void setLongestStreak(int longestStreak) {
        this.longestStreak = longestStreak;
    }
}