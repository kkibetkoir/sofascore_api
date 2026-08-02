package com.appnet.android.football.sofa.data;

public class Promotion {
    private int id;
    private String name;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Promotion) && this.id == ((Promotion) obj).id) {
            return true;
        }
        return false;
    }
}
