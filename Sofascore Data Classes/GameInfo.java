package com.appnet.android.football.sofa.data;

import java.util.List;

public class GameInfo {
    private int game;
    private List<GamePoint> points;
    private GameScore score;

    public int getGame() {
        return this.game;
    }

    public List<GamePoint> getPoints() {
        return this.points;
    }

    public GameScore getScore() {
        return this.score;
    }
}
