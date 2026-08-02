package com.appnet.android.football.sofa.data;

import java.util.List;

public class WebApiDataResponse {
    private SportItem sportItem;

    public SportItem getSportItem() {
        return this.sportItem;
    }

    public List<GameTournament> getTournaments() {
        SportItem sportItem2 = this.sportItem;
        if (sportItem2 == null) {
            return null;
        }
        return sportItem2.getTournaments();
    }
}
