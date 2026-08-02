package com.appnet.android.football.sofa.data;

public class TopPlayerItem {
    private String formattedValue;
    private int matches;
    private boolean playedEnough;
    private Person player;
    private Team team;

    public Person getPlayer() {
        return this.player;
    }

    public Team getTeam() {
        return this.team;
    }

    public int getMatches() {
        return this.matches;
    }

    public String getFormattedValue() {
        return this.formattedValue;
    }

    public boolean isPlayedEnough() {
        return this.playedEnough;
    }
}
