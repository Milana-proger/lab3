package com.example.lab3.analysis;


import com.example.lab3.model.Mission;
import com.example.lab3.ui.MissionReportStrategy;

public interface MissionAnalyzer {
    String analyze(); // для пункта 8
    void addMissionToAnalyze(Mission mission); // для пункта 3. потенциально можно анализировать несколько миссий
    void resetAnalyzer(); // для метода analyze();
    void setMissionReportStrategy(MissionReportStrategy missionReportStrategy);
}
