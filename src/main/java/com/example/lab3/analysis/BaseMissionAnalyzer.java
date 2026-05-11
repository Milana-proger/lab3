package com.example.lab3.analysis;


import com.example.lab3.model.Mission;
import com.example.lab3.ui.DetailedMissionReportStrategy;
import com.example.lab3.ui.MissionReportStrategy;

import java.util.ArrayList;
import java.util.List;

public class BaseMissionAnalyzer implements MissionAnalyzer {
    public final static MissionReportStrategy DEFAULT_STRATEGY = new DetailedMissionReportStrategy();
    private MissionReportStrategy missionReportStrategy;
    private final List<Mission> missionsToAnalyze = new ArrayList<>();

    public BaseMissionAnalyzer() {
        this.missionReportStrategy = DEFAULT_STRATEGY;
    }

    public BaseMissionAnalyzer(MissionReportStrategy missionReportStrategy) {
        this.missionReportStrategy = missionReportStrategy;
    }

    @Override
    public String analyze() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i<missionsToAnalyze.size(); i++) {
            stringBuilder.append(missionReportStrategy.generateMission(missionsToAnalyze.get(i)));
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    @Override
    public void addMissionToAnalyze(Mission mission) {
        if (mission != null) {
            missionsToAnalyze.add(mission);
        }
    }

    @Override
    public void resetAnalyzer() {
        this.missionsToAnalyze.clear();
    }

    @Override
    public void setMissionReportStrategy(MissionReportStrategy missionReportStrategy) {
        this.missionReportStrategy = missionReportStrategy;
    }
}