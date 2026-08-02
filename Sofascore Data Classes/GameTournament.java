package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GameTournament {
    @SerializedName("events")
    @Expose
    private List<Event> events;
    private transient boolean isEventTournament = false;
    @SerializedName("season")
    @Expose
    private Season season;
    @SerializedName("tournament")
    @Expose
    private Tournament tournament;

    public Tournament getTournament() {
        return this.tournament;
    }

    public List<Event> getEvents() {
        Tournament tournament2;
        if (this.events != null && !this.isEventTournament) {
            this.isEventTournament = true;
            Season season2 = this.season;
            if (!(season2 == null || (tournament2 = this.tournament) == null)) {
                tournament2.setCurrentSeasonId(season2);
            }
            for (Event tournament3 : this.events) {
                tournament3.setTournament(this.tournament);
            }
        }
        return this.events;
    }

    public Event getEvent() {
        List<Event> events2 = getEvents();
        if (events2 == null || events2.isEmpty()) {
            return null;
        }
        return events2.get(0);
    }

    public Season getSeason() {
        return this.season;
    }

    public void setTournament(Tournament tournament2) {
        this.tournament = tournament2;
    }

    public void setEvents(List<Event> list) {
        this.events = list;
    }
}
