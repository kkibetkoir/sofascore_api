package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public class Tournament {
    @SerializedName("category")
    @Expose
    private Category category;
    private transient Season currentSeason;
    @SerializedName("id")
    @Expose
    private int id;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("uniqueId")
    @Expose
    private int uniqueId = 0;
    @SerializedName("uniqueTournament")
    @Expose
    private UniqueTournament uniqueTournament;

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }

    public int getUniqueId() {
        UniqueTournament uniqueTournament2;
        if (this.uniqueId == 0 && (uniqueTournament2 = this.uniqueTournament) != null) {
            this.uniqueId = uniqueTournament2.getId();
        }
        return this.uniqueId;
    }

    public Season getCurrentSeason() {
        return this.currentSeason;
    }

    public void setCurrentSeasonId(Season season) {
        this.currentSeason = season;
    }

    public UniqueTournament getUniqueTournament() {
        return this.uniqueTournament;
    }

    public Category getCategory() {
        return this.category;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Tournament tournament = (Tournament) obj;
        if (this.id == tournament.id && this.uniqueId == tournament.uniqueId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.id), Integer.valueOf(this.uniqueId)});
    }
}
