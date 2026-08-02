package com.appnet.android.football.sofa.data;

public class Season {
    private boolean hasCupTree;
    private boolean hasEvents;
    private boolean hasGoalScorers;
    private boolean hasStandings;
    private boolean hasTopPlayers;
    private boolean hasTopTeams;
    private boolean hasTournamentInfo;
    private int id;
    private String name;
    private String year;

    public String getName() {
        return this.name;
    }

    public String getYear() {
        return this.year;
    }

    public int getId() {
        return this.id;
    }

    public boolean isHasEvents() {
        return this.hasEvents;
    }

    public boolean isHasStandings() {
        return this.hasStandings;
    }

    public boolean isHasGoalScorers() {
        return this.hasGoalScorers;
    }

    public boolean isHasTournamentInfo() {
        return this.hasTournamentInfo;
    }

    public boolean isHasCupTree() {
        return this.hasCupTree;
    }

    public boolean isHasTopPlayers() {
        return this.hasTopPlayers;
    }

    public boolean isHasTopTeams() {
        return this.hasTopTeams;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setHasEvents(boolean z) {
        this.hasEvents = z;
    }

    public void setHasStandings(boolean z) {
        this.hasStandings = z;
    }

    public void setHasGoalScorers(boolean z) {
        this.hasGoalScorers = z;
    }

    public void setHasTournamentInfo(boolean z) {
        this.hasTournamentInfo = z;
    }

    public void setHasCupTree(boolean z) {
        this.hasCupTree = z;
    }

    public void setHasTopPlayers(boolean z) {
        this.hasTopPlayers = z;
    }

    public void setHasTopTeams(boolean z) {
        this.hasTopTeams = z;
    }

    public void setName(String str) {
        this.name = str;
    }
}
