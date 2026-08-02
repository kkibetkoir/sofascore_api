package com.appnet.android.football.sofa.data;

import java.util.List;

public class Statistic {
    private List<Period> periods;

    public List<Period> getPeriods() {
        return this.periods;
    }

    public Period getAll() {
        List<Period> list = this.periods;
        if (!(list == null || list.size() == 0)) {
            for (Period next : this.periods) {
                if ("ALL".equalsIgnoreCase(next.getPeriod())) {
                    return next;
                }
            }
        }
        return null;
    }

    public static class Period {
        private List<Group> groups;
        private String period;

        public String getPeriod() {
            return this.period;
        }

        public List<Group> getGroups() {
            return this.groups;
        }
    }

    public static class Group {
        private String groupName;
        private List<Item> statisticsItems;

        public String getGroupName() {
            return this.groupName;
        }

        public List<Item> getStatisticsItems() {
            return this.statisticsItems;
        }
    }

    public static class Item {
        private String away;
        private int compareCode;
        private String home;
        private String name;

        public String getName() {
            return this.name;
        }

        public String getHome() {
            return this.home;
        }

        public String getAway() {
            return this.away;
        }

        public int getCompareCode() {
            return this.compareCode;
        }
    }
}
