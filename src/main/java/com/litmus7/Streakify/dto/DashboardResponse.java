package com.litmus7.Streakify.dto;

import java.util.List;

public class DashboardResponse {

    private int totalHabits;
    private int activeHabits;
    private int completedToday;
    private List<StreakResponse> currentStreaks;
    private int consistencyScore;


    public int getTotalHabits() { return totalHabits; }
    public void setTotalHabits(int totalHabits) { this.totalHabits = totalHabits; }

    public int getActiveHabits() { return activeHabits; }
    public void setActiveHabits(int activeHabits) { this.activeHabits = activeHabits; }

    public int getCompletedToday() { return completedToday; }
    public void setCompletedToday(int completedToday) { this.completedToday = completedToday; }

    public List<StreakResponse> getCurrentStreaks() { return currentStreaks; }
    public void setCurrentStreaks(List<StreakResponse> currentStreaks) { this.currentStreaks = currentStreaks; }

    public int getConsistencyScore() { return consistencyScore; }
    public void setConsistencyScore(int consistencyScore) { this.consistencyScore = consistencyScore; }
}