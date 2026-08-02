package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Event {
    @SerializedName("awayScore")
    @Expose
    private Score awayScore;
    @SerializedName("awayTeam")
    @Expose
    private Team awayTeam;
    @SerializedName("bestAwayTeamPlayer")
    @Expose
    private BestPlayer bestAwayTeamPlayer;
    @SerializedName("bestHomeTeamPlayer")
    @Expose
    private BestPlayer bestHomeTeamPlayer;
    @SerializedName("defaultPeriodCount")
    @Expose
    private int defaultPeriodCount;
    @SerializedName("formatedStartDate")
    @Expose
    private String formatedStartDate;
    @SerializedName("homeScore")
    @Expose
    private Score homeScore;
    @SerializedName("homeTeam")
    @Expose
    private Team homeTeam;
    @SerializedName("id")
    @Expose
    private int id;
    @SerializedName("referee")
    @Expose
    private Referee referee;
    @SerializedName("roundInfo")
    @Expose
    private Round roundInfo;
    @SerializedName("startTime")
    @Expose
    private String startTime;
    @SerializedName("startTimestamp")
    @Expose
    private long startTimestamp;
    @SerializedName("status")
    @Expose
    private Status status;
    private String statusDescription;
    @SerializedName("tournament")
    private Tournament tournament;
    @SerializedName("venue")
    @Expose
    private Venue venue;

    public Team getHomeTeam() {
        return this.homeTeam;
    }

    public Team getAwayTeam() {
        return this.awayTeam;
    }

    public Venue getVenue() {
        return this.venue;
    }

    public Score getHomeScore() {
        return this.homeScore;
    }

    public Score getAwayScore() {
        return this.awayScore;
    }

    public BestPlayer getBestHomeTeamPlayer() {
        return this.bestHomeTeamPlayer;
    }

    public BestPlayer getBestAwayTeamPlayer() {
        return this.bestAwayTeamPlayer;
    }

    public long getStartTimestamp() {
        return this.startTimestamp * 1000;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getFormatedStartDate() {
        return this.formatedStartDate;
    }

    public Round getRoundInfo() {
        return this.roundInfo;
    }

    public Status getStatus() {
        return this.status;
    }

    public int getId() {
        return this.id;
    }

    public int getDefaultPeriodCount() {
        return this.defaultPeriodCount;
    }

    public String getNameStadium() {
        Venue venue2 = this.venue;
        if (venue2 == null) {
            return "";
        }
        return venue2.getNameStadium();
    }

    public int getCurrentHomeScore() {
        Score score = this.homeScore;
        if (score == null) {
            return 0;
        }
        return score.getCurrent();
    }

    public int getCurrentAwayScore() {
        Score score = this.awayScore;
        if (score == null) {
            return 0;
        }
        return score.getCurrent();
    }

    public Tournament getTournament() {
        return this.tournament;
    }

    /* access modifiers changed from: package-private */
    public void setTournament(Tournament tournament2) {
        this.tournament = tournament2;
    }

    public String getStatusDescription() {
        return this.statusDescription;
    }

    public Referee getReferee() {
        return this.referee;
    }

    public String getRefereeName() {
        Referee referee2 = this.referee;
        return referee2 != null ? referee2.getName() : "";
    }
}
