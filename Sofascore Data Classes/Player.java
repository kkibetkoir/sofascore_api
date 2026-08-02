package com.appnet.android.football.sofa.data;

public class Player extends Person {
    private int age;
    private long contractUntilTimestamp;
    private long dateOfBirthTimestamp;
    private DetailedPositions detailedPositions;
    private String flag;
    private int height;
    private long marketValue;
    private String marketValueCurrency;
    private String nationality;
    private String position;
    private String preferredFoot;
    private int shirtNumber = -1;
    private Team team;

    public Team getTeam() {
        return this.team;
    }

    public int getShirtNumber() {
        return this.shirtNumber;
    }

    public String getPosition() {
        return this.position;
    }

    public int getHeight() {
        return this.height;
    }

    public String getPreferredFoot() {
        return this.preferredFoot;
    }

    public String getNationality() {
        return this.nationality;
    }

    public long getDateOfBirthTimestamp() {
        return this.dateOfBirthTimestamp * 1000;
    }

    public long getContractUntilTimestamp() {
        return this.contractUntilTimestamp * 1000;
    }

    public String getMarketValueCurrency() {
        return this.marketValueCurrency;
    }

    public String getFlag() {
        return this.flag;
    }

    public long getMarketValue() {
        return this.marketValue;
    }

    public int getAge() {
        return this.age;
    }

    public String getDetailedPostionUnit() {
        DetailedPositions detailedPositions2 = this.detailedPositions;
        if (detailedPositions2 == null) {
            return null;
        }
        return detailedPositions2.getUnit();
    }

    public String getDetailedPostionGroup() {
        DetailedPositions detailedPositions2 = this.detailedPositions;
        if (detailedPositions2 == null) {
            return null;
        }
        return detailedPositions2.getGroup();
    }

    public String getDetailedPostionAbbreviation() {
        DetailedPositions detailedPositions2 = this.detailedPositions;
        if (detailedPositions2 == null) {
            return null;
        }
        return detailedPositions2.getAbbreviation();
    }

    private class DetailedPositions {
        String abbreviation;
        String group;
        String unit;

        private DetailedPositions() {
        }

        public String getUnit() {
            return this.unit;
        }

        public String getGroup() {
            return this.group;
        }

        public String getAbbreviation() {
            return this.abbreviation;
        }
    }
}
