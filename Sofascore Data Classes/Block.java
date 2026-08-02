package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Block implements Comparable<Block> {
    private String awayTeamScore;
    private int blockId;
    private List<Integer> events;
    private boolean finished;
    private String homeTeamScore;
    @SerializedName("id")
    @Expose
    private int id;
    private int matchesInRound;
    private int order;
    private List<Participant> participants;

    public int compareTo(Block block) {
        int i = this.order;
        int i2 = block.order;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    public int getId() {
        return this.id;
    }

    public int getBlockId() {
        return this.blockId;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public int getMatchesInRound() {
        return this.matchesInRound;
    }

    public int getOrder() {
        return this.order;
    }

    public String getHomeTeamScore() {
        return this.homeTeamScore;
    }

    public String getAwayTeamScore() {
        return this.awayTeamScore;
    }

    public List<Participant> getParticipants() {
        return this.participants;
    }

    public List<Integer> getEvents() {
        return this.events;
    }
}
