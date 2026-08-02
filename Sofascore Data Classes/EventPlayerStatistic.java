package com.appnet.android.football.sofa.data;

import java.util.List;

public class EventPlayerStatistic {
    private List<PlayerStatistic> away;
    private List<PlayerStatistic> home;

    public List<PlayerStatistic> getHome() {
        return this.home;
    }

    public List<PlayerStatistic> getAway() {
        return this.away;
    }
}
