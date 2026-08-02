package com.appnet.android.football.sofa.data;

import java.util.List;

public class TeamTransfer {
    private List<PlayerTransfer> in;
    private List<PlayerTransfer> out;

    public List<PlayerTransfer> getOut() {
        return this.out;
    }

    public List<PlayerTransfer> getIn() {
        return this.in;
    }
}
