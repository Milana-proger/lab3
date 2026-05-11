package com.example.lab3.config;

import com.example.lab3.analysis.BaseMissionAnalyzer;
import com.example.lab3.analysis.MissionAnalyzer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnalyzeConfig {
    @Bean
    public MissionAnalyzer getMissionAnalyzer() {
        return new BaseMissionAnalyzer();
    }
}
