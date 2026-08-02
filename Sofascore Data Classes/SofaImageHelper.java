package com.appnet.android.football.sofa.helper;

public final class SofaImageHelper {
    private static final String SOFA_IMG_MANAGER_URL = "https://api.sofascore.com/api/v1/manager/";
    private static final String SOFA_IMG_PLAYER_URL = "https://api.sofascore.app/api/v1/player/";
    private static final String SOFA_IMG_TEAM_URL = "https://img.sofascore.com/api/v1/team/";
    private static final String SOFA_LEAGUE_URL = "https://api.sofascore.com/api/v1/unique-tournament/";

    public static String getSofaImgPlayer(int i) {
        return SOFA_IMG_PLAYER_URL + i + "/image";
    }

    public static String getSofaImgTeam(int i) {
        return SOFA_IMG_TEAM_URL + i + "/image";
    }

    public static String getSofaImgManager(int i) {
        return SOFA_IMG_MANAGER_URL + i + "/image";
    }

    public static String getSofaImgLeague(int i) {
        return SOFA_LEAGUE_URL + i + "/image";
    }
}
