package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LineupsPlayer {
    @SerializedName("captain")
    @Expose
    private boolean captain;
    @SerializedName("player")
    @Expose
    private Person player;
    @SerializedName("positionNameshort")
    @Expose
    private String positionNameshort;
    @SerializedName("rating")
    @Expose
    private String rating;
    @SerializedName("shirtNumber")
    @Expose
    private int shirtNumber;
    @SerializedName("substitute")
    @Expose
    private boolean substitute;

    public Person getPlayer() {
        return this.player;
    }

    public int getShirtNumber() {
        return this.shirtNumber;
    }

    public boolean isCaptain() {
        return this.captain;
    }

    public String getRating() {
        return this.rating;
    }

    public String getPositionNameshort() {
        return this.positionNameshort;
    }

    public boolean isSubstitute() {
        return this.substitute;
    }
}
