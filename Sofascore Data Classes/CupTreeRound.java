package com.appnet.android.football.sofa.data;

import java.util.List;

public class CupTreeRound {
    private List<Block> blocks;
    private String description;
    private int id;
    private int order;
    private int type;

    public int getId() {
        return this.id;
    }

    public int getOrder() {
        return this.order;
    }

    public String getDescription() {
        return this.description;
    }

    public List<Block> getBlocks() {
        return this.blocks;
    }

    public int getType() {
        return this.type;
    }
}
