package com.appnet.android.football.sofa.data;

public class TableRow {
    private String points;
    private String position;
    private Promotion promotion;
    private Team team;
    private TableField totalFields;

    public Team getTeam() {
        return this.team;
    }

    public String getPoints() {
        return this.points;
    }

    public TableField getTotalFields() {
        return this.totalFields;
    }

    public String getPosition() {
        return this.position;
    }

    public Promotion getPromotion() {
        return this.promotion;
    }
}
