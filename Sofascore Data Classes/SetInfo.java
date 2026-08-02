package com.appnet.android.football.sofa.data;

import java.util.List;

public class SetInfo {
    private List<GameInfo> games;
    private int set;

    public int getSet() {
        return this.set;
    }

    public List<GameInfo> getGames() {
        return this.games;
    }
}
