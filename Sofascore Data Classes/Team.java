package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Team {
    private int established;
    private ExtraInfo extraInfo;
    @SerializedName("flag")
    @Expose
    private String flag;
    private long foundationDateTimestamp;
    @SerializedName("fullName")
    @Expose
    private String fullName;
    private String gender;
    @SerializedName("id")
    @Expose
    private int id;
    private Manager manager;
    @SerializedName("name")
    @Expose
    private String name;
    private String nameCode;
    private boolean national;
    @SerializedName("shortName")
    @Expose
    private String shortName;
    private TeamColor teamColors;
    private TeamTransfer transfers;
    private Venue venue;

    public int getId() {
        return this.id;
    }

    public String getShortName() {
        return this.shortName;
    }

    public String getName() {
        return this.name;
    }

    public long getFoundationDateTimestamp() {
        return this.foundationDateTimestamp * 1000;
    }

    public Venue getVenue() {
        return this.venue;
    }

    public TeamColor getTeamColors() {
        return this.teamColors;
    }

    public Manager getManager() {
        return this.manager;
    }

    public TeamTransfer getTransfers() {
        return this.transfers;
    }

    public int getEstablished() {
        return this.established;
    }

    public String getNameCode() {
        return this.nameCode;
    }

    public String getGender() {
        return this.gender;
    }

    public boolean isNational() {
        return this.national;
    }

    public ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getFlag() {
        return this.flag;
    }
}
