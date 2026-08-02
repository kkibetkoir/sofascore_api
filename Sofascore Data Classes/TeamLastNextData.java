package com.appnet.android.football.sofa.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class TeamLastNextData {
    private static final int MAX = 5;
    @SerializedName("last")
    @Expose
    private Game last;
    private transient List<Event> lastEvents;
    private transient List<Event> lastNextEvents;
    @SerializedName("next")
    @Expose
    private Game next;
    private transient List<Event> nextEvents;

    public List<Event> getLastEvents() {
        if (this.lastEvents == null) {
            this.lastEvents = new ArrayList();
            Game game = this.last;
            if (!(game == null || game.getTournaments() == null)) {
                int size = this.last.getTournaments().size();
                if (size > 5) {
                    size = 5;
                }
                for (int i = 0; i < size; i++) {
                    this.lastEvents.addAll(this.last.getTournaments().get(i).getEvents());
                }
            }
        }
        return this.lastEvents;
    }

    public List<Event> getNextEvents() {
        if (this.nextEvents == null) {
            this.nextEvents = new ArrayList();
            Game game = this.next;
            if (!(game == null || game.getTournaments() == null)) {
                int size = this.next.getTournaments().size();
                if (size > 5) {
                    size = 5;
                }
                for (int i = 0; i < size; i++) {
                    this.nextEvents.addAll(this.next.getTournaments().get(i).getEvents());
                }
            }
        }
        return this.nextEvents;
    }

    public List<Event> getLastNextEvents() {
        if (this.lastNextEvents == null) {
            this.lastNextEvents = new ArrayList();
            int size = getLastEvents().size();
            int i = 5;
            if (size > 5) {
                size = 5;
            }
            if (size > 0) {
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    this.lastNextEvents.add(getLastEvents().get(i2));
                }
            }
            int size2 = getNextEvents().size();
            if (size2 <= 5) {
                i = size2;
            }
            for (int i3 = 0; i3 < i; i3++) {
                this.lastNextEvents.add(getNextEvents().get(i3));
            }
        }
        return this.lastNextEvents;
    }

    public List<GameTournament> getAllTournament() {
        ArrayList arrayList = new ArrayList();
        Game game = this.next;
        if (!(game == null || game.getTournaments() == null)) {
            for (GameTournament next2 : this.next.getTournaments()) {
                if (next2.getEvents() != null) {
                    Collections.reverse(next2.getEvents());
                    arrayList.add(next2);
                }
            }
        }
        Game game2 = this.last;
        if (!(game2 == null || game2.getTournaments() == null)) {
            for (GameTournament next3 : this.last.getTournaments()) {
                if (next3.getEvents() != null) {
                    boolean z = false;
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        GameTournament gameTournament = (GameTournament) it.next();
                        if (next3.getTournament().getId() == gameTournament.getTournament().getId()) {
                            gameTournament.getEvents().addAll(next3.getEvents());
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        arrayList.add(next3);
                    }
                }
            }
        }
        return arrayList;
    }
}
