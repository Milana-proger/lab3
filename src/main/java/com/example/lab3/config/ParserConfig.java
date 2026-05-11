package com.example.lab3.config;

import com.example.lab3.parser.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParserConfig {
    @Bean
    public MissionParserFactory getMissionParserFactory() {
        MissionParserFactory missionParserFactory = new MissionParserFactory();
        missionParserFactory.registrMissionParser(new JsonMissionParser());
        missionParserFactory.registrMissionParser(new TxtMissionParser());
        missionParserFactory.registrMissionParser(new XmlMissionParser());
        missionParserFactory.registrMissionParser(new YamlMissionParser());
        missionParserFactory.registrMissionParser(new WithoutExtendtionMissionParser());
        missionParserFactory.registrMissionParser(new TxtSectionMissionParser());
        return missionParserFactory;
    }
}