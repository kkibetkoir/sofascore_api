package com.appnet.android.football.sofa.data;

import java.util.List;

public class GroupTournament {
    private String name;
    private List<UniqueTournament> uniqueTournaments;

    public String getName() {
        return this.name;
    }

    public List<UniqueTournament> getUniqueTournaments() {
        return this.uniqueTournaments;
    }
}
