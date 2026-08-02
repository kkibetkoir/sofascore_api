package com.appnet.android.football.sofa.data;

public class UniqueTournament {
    private Category category;
    private int id;
    private String name;
    private String slug;

    public String getName() {
        return this.name;
    }

    public String getSlug() {
        return this.slug;
    }

    public int getId() {
        return this.id;
    }

    public Category getCategory() {
        return this.category;
    }
}
