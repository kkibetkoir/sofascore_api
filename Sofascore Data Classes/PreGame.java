package com.appnet.android.football.sofa.data;

import java.util.List;

public class PreGame {
    private Team awayTeam;
    private Team homeTeam;

    public List<String> getHomeTeamPerformance() {
        Team team = this.homeTeam;
        if (team == null) {
            return null;
        }
        return team.getForm();
    }

    public List<String> getAwayTeamPerformance() {
        Team team = this.awayTeam;
        if (team == null) {
            return null;
        }
        return team.getForm();
    }

    private class Team {
        List<String> form;
        int position;
        String value;

        private Team() {
        }

        public List<String> getForm() {
            return this.form;
        }
    }
}
