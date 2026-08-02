package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.SerializedName;

public class TableField {
    private String drawsTotal;
    private String gb;
    private String goalsTotal;
    @SerializedName("L10TOTAL")
    private String l10total;
    private String league_lossNOTTotal;
    private String league_lossOverTimeTotal;
    private String league_lossTotal;
    private String league_matchesTotal;
    private String league_pointsTotal;
    private String league_streak;
    private String league_winTotal;
    private String lossShootoutTotal;
    private String lossesTotal;
    @SerializedName("LTOTAL")
    private String ltotal;
    private String matchesTotal;
    private String pointsTotal;
    private String streakTotal;
    private String winsTotal;
    @SerializedName("WTOTAL")
    private String wtotal;

    public String getMatchesTotal() {
        return this.matchesTotal;
    }

    public String getWinsTotal() {
        return this.winsTotal;
    }

    public String getDrawsTotal() {
        return this.drawsTotal;
    }

    public String getLossTotal() {
        return this.lossesTotal;
    }

    public String getGoalsTotal() {
        return this.goalsTotal;
    }

    public String getLeagueWinTotal() {
        return this.league_winTotal;
    }

    public String getLeagueLossTotal() {
        return this.league_lossTotal;
    }

    public String getPointsTotal() {
        return this.pointsTotal;
    }

    public String getGb() {
        return this.gb;
    }

    public String getWtotal() {
        return this.wtotal;
    }

    public String getLtotal() {
        return this.ltotal;
    }

    public String getL10total() {
        return this.l10total;
    }

    public String getStreaktotal() {
        return this.streakTotal;
    }

    public String getLeagueMatchesTotal() {
        return this.league_matchesTotal;
    }

    public String getLeagueLossNOTTotal() {
        return this.league_lossNOTTotal;
    }

    public String getLeagueLossOverTimeTotal() {
        return this.league_lossOverTimeTotal;
    }

    public String getLeaguePointsTotal() {
        return this.league_pointsTotal;
    }

    public String getLeagueStreak() {
        return this.league_streak;
    }

    public String getLossShootoutTotal() {
        return this.lossShootoutTotal;
    }
}
