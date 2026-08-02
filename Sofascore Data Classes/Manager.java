package com.appnet.android.football.sofa.data;

import java.util.Calendar;
import java.util.List;

public class Manager extends Person {
    private transient int age = 0;
    private List<ManagerCareer> careerHistory;
    private long dateOfBirthTimestamp;
    private String flag;
    private GeneralInfo generalInfo;
    private String nationality;
    private ManagerPerformance performance;
    private Team team;

    public Team getTeam() {
        return this.team;
    }

    public String getNationality() {
        return this.nationality;
    }

    public long getDateOfBirthTimestamp() {
        return this.dateOfBirthTimestamp * 1000;
    }

    public String getFlag() {
        return this.flag;
    }

    public int getAge() {
        if (this.age == 0) {
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(this.dateOfBirthTimestamp * 1000);
            this.age = Calendar.getInstance().get(1) - instance.get(1);
        }
        return this.age;
    }

    public GeneralInfo getGeneralInfo() {
        return this.generalInfo;
    }

    public ManagerPerformance getPerformance() {
        return this.performance;
    }

    public List<ManagerCareer> getCareerHistory() {
        return this.careerHistory;
    }
}
