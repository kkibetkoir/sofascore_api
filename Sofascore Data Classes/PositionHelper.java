package com.appnet.android.football.sofa.helper;

import android.content.res.Resources;
import com.footballtv.footballlivescore.R;

public final class PositionHelper {
    public static String getPosition(Resources resources, String str) {
        if ("D".equals(str)) {
            return resources.getString(R.string.position_defender);
        }
        if ("G".equals(str)) {
            return resources.getString(R.string.position_goalkeeper);
        }
        if ("M".equals(str)) {
            return resources.getString(R.string.position_midfielder);
        }
        return "F".equals(str) ? resources.getString(R.string.position_forward) : str;
    }

    public static String getPreferFoot(Resources resources, String str) {
        if ("Left".equalsIgnoreCase(str)) {
            return resources.getString(R.string.player_preferred_left_foot);
        }
        if ("Right".equals(str)) {
            return resources.getString(R.string.player_preferred_right_foot);
        }
        return "Both".equals(str) ? resources.getString(R.string.player_preferred_both_foot) : str;
    }
}
