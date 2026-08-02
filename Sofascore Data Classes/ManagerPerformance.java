package com.appnet.android.football.sofa.data;

public class ManagerPerformance {
    private int draws;
    private int goalsConceded;
    private int goalsScored;
    private int losses;
    private int total;
    private int totalPoints;
    private int wins;

    public int getTotal() {
        return this.total;
    }

    public int getWins() {
        return this.wins;
    }

    public int getDraws() {
        return this.draws;
    }

    public int getLosses() {
        return this.losses;
    }

    public int getGoalsScored() {
        return this.goalsScored;
    }

    public int getGoalsConceded() {
        return this.goalsConceded;
    }

    public int getTotalPoints() {
        return this.totalPoints;
    }
}
