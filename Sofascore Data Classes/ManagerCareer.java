package com.appnet.android.football.sofa.data;

public class ManagerCareer {
    private float averageGoalsConceded;
    private float averageGoalsScored;
    private int days;
    private int draws;
    private long endTimestamp;
    private int losses;
    private int matches;
    private transient float pointsPerMatch = 0.0f;
    private long startTimestamp;
    private Team team;
    private int wins;

    public Team getTeam() {
        return this.team;
    }

    public int getDays() {
        return this.days;
    }

    public int getMatches() {
        return this.matches;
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

    public float getAverageGoalsScored() {
        return this.averageGoalsScored;
    }

    public float getAverageGoalsConceded() {
        return this.averageGoalsConceded;
    }

    public long getStartTimestamp() {
        return this.startTimestamp * 1000;
    }

    public long getEndTimestamp() {
        return this.endTimestamp * 1000;
    }

    public float getPointsPerMatch() {
        int i = this.matches;
        if (i == 0) {
            return 0.0f;
        }
        if (this.pointsPerMatch == 0.0f) {
            this.pointsPerMatch = ((((float) this.wins) * 3.0f) + ((float) this.draws)) / ((float) i);
        }
        return this.pointsPerMatch;
    }
}
