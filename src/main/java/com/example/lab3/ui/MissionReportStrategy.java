package com.example.lab3.ui;

import com.example.lab3.model.Mission;

public interface MissionReportStrategy {
    String generateMission(Mission mission);
    String getFormatName();
}
