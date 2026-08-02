package com.appnet.android.football.sofa.data;

import com.footballtv.footballscoreapp.Constant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TableRowsData {
    private String name;
    private transient List<Integer> promotionKeys;
    private LinkedHashMap<Integer, Promotion> promotions;
    private List<TableRow> tableRows;

    public List<TableRow> getTableRows() {
        return this.tableRows;
    }

    public String getName() {
        return this.name;
    }

    public HashMap<Integer, Promotion> getPromotions() {
        return this.promotions;
    }

    public List<Integer> getPromotionKeys() {
        if (this.promotionKeys == null) {
            this.promotionKeys = new ArrayList();
            LinkedHashMap<Integer, Promotion> linkedHashMap = this.promotions;
            if (linkedHashMap != null) {
                for (Map.Entry next : linkedHashMap.entrySet()) {
                    if (!Constant.SOFA_STANDING_PROMOTION_RELEGATION.equalsIgnoreCase(((Promotion) next.getValue()).getName())) {
                        this.promotionKeys.add((Integer) next.getKey());
                    }
                }
            }
            Collections.sort(this.promotionKeys);
        }
        return this.promotionKeys;
    }
}
