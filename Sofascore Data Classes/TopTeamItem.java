package com.appnet.android.football.sofa.data;

public class TopTeamItem {
    private int bestRanking;
    private String formattedValue;
    private int matches;
    private int points;
    private int ranking;
    private Team team;

    public Team getTeam() {
        return this.team;
    }

    public int getMatches() {
        return this.matches;
    }

    public String getFormattedValue() {
        return this.formattedValue;
    }

    public int getPoints() {
        return this.points;
    }

    public int getRanking() {
        return this.ranking;
    }

    public int getBestRanking() {
        return this.bestRanking;
    }
}
