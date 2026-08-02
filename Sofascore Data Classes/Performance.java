package com.appnet.android.football.sofa.data;

public class Performance {
    private int eventId;
    private Opponent opponent;
    private float points;
    private String winFlag;

    public int getEventId() {
        return this.eventId;
    }

    public float getPoints() {
        return this.points;
    }

    public String getWinFlag() {
        return this.winFlag;
    }

    public Opponent getOpponent() {
        return this.opponent;
    }
}
