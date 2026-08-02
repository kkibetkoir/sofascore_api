package com.appnet.android.football.sofa.data;

public class Participant implements Comparable<Participant> {
    private int id;
    private int order;
    private Team team;
    private boolean winner;

    public int compareTo(Participant participant) {
        int i = this.order;
        int i2 = participant.order;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public int getId() {
        return this.id;
    }

    public Team getTeam() {
        return this.team;
    }

    public boolean isWinner() {
        return this.winner;
    }

    public int getOrder() {
        return this.order;
    }
}
