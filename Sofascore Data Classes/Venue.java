package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Venue {
    private City city;
    private int id;
    @SerializedName("stadium")
    @Expose
    private Stadium stadium;

    public Stadium getStadium() {
        return this.stadium;
    }

    public City getCity() {
        return this.city;
    }

    public int getId() {
        return this.id;
    }

    public String getNameStadium() {
        Stadium stadium2 = this.stadium;
        return stadium2 != null ? stadium2.getName() : "";
    }
}
