package com.appnet.android.football.sofa.data;

public class Category implements Comparable<Category> {
    private String flag;
    private int id;
    private String name;
    private int priority;
    private String slug;

    public String getName() {
        return this.name;
    }

    public String getFlag() {
        return this.flag;
    }

    public int getPriority() {
        return this.priority;
    }

    public int getId() {
        return this.id;
    }

    public String getSlug() {
        return this.slug;
    }

    public int compareTo(Category category) {
        int i = this.priority;
        int i2 = category.priority;
        if (i > i2) {
            return -1;
        }
        if (i < i2) {
            return 1;
        }
        return this.name.compareToIgnoreCase(category.getName());
    }
}
