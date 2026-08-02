package com.appnet.android.football.sofa.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PositionPlayers {
    private List<Player> players;
    private String position;

    public String getPosition() {
        return this.position;
    }

    public List<Player> getPlayers() {
        return this.players;
    }

    public static List<PositionPlayers> valueOf(List<Player> list) {
        HashMap hashMap = new HashMap();
        for (Player next : list) {
            String position2 = next.getPosition();
            if (!hashMap.containsKey(position2)) {
                hashMap.put(position2, new ArrayList());
            }
            ((List) hashMap.get(position2)).add(next);
        }
        ArrayList arrayList = new ArrayList();
        for (Object entry : hashMap.entrySet()) {
            PositionPlayers positionPlayers = new PositionPlayers();
            ArrayList arrayList2 = new ArrayList();
            positionPlayers.players = arrayList2;
            arrayList2.addAll((Collection) entry);
            positionPlayers.position = (String) entry;
            arrayList.add(positionPlayers);
        }
        return arrayList;
    }
}
