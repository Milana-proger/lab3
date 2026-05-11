package com.example.lab3.ui;

import lombok.Getter;

@Getter
public enum MissionReportType {
    DETAILED(new DetailedMissionReportStrategy(), "DETAILED"),
    SHORT(new DetailedMissionReportStrategy(), "SHORT");

    private final MissionReportStrategy strategy;
    private final String name;

    MissionReportType(MissionReportStrategy strategy, String name) {
        this.strategy = strategy;
        this.name = name;
    }
}
