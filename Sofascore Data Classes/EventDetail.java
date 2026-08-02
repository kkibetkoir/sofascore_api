package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class EventDetail {
    @SerializedName("game")
    @Expose
    private Game game;

    public Game getGame() {
        return this.game;
    }

    public GameTournament getGameTournament() {
        Game game2 = this.game;
        if (game2 == null || game2.getTournaments() == null || this.game.getTournaments().isEmpty()) {
            return null;
        }
        return this.game.getTournaments().get(0);
    }
}
