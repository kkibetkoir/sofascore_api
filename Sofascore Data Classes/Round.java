package com.appnet.android.football.sofa.data;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Round {
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("round")
    @Expose
    private int round;

    public int getRound() {
        return this.round;
    }

    public String getName() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Round)) {
            return false;
        }
        Round round2 = (Round) obj;
        if (round2.round != this.round) {
            return false;
        }
        if (!TextUtils.isEmpty(this.name) || !TextUtils.isEmpty(round2.getName()) || round2.round != this.round) {
            return !TextUtils.isEmpty(this.name) && this.name.equals(round2.getName()) && round2.round == this.round;
        }
        return true;
    }

    public int hashCode() {
        int i = 527 + this.round;
        return !TextUtils.isEmpty(this.name) ? (i * 31) + this.name.hashCode() : i;
    }
}
