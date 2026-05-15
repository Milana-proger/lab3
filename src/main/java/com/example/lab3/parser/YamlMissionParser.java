package com.example.lab3.parser;

import com.example.lab3.exception.MissionParserException;
import com.example.lab3.model.*;
import org.yaml.snakeyaml.Yaml;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class YamlMissionParser implements MissionParser {

    private final DomainObjectFactory domainObjectFactory = new DomainObjectFactory();
    private final Yaml yaml = new Yaml();

    @Override
    public Mission parse(String data) throws MissionParserException {
        Map<String, Object> yamlMaps = yaml.load(data);
        Mission.MissionBuilder missionBuilder = Mission.builder()
                .missionId(getString(yamlMaps, "missionId"))
                .date(getDate(yamlMaps, "date"))
                .location(getString(yamlMaps, "location"))
                .outcome(getString(yamlMaps, "outcome"))
                .damageCost(getLong(yamlMaps, "damageCost"))
                .note(getString(yamlMaps, "comment"));
        Map<String, Object> curseMap = (Map<String, Object>) yamlMaps.get("curse");
        if (curseMap != null) {
            Curse curse = domainObjectFactory.createCurse(getString(curseMap, "name"),
                    getString(curseMap, "threatLevel"));
            missionBuilder.curse(curse);
        }
        List<Map<String, Object>> sorcerersMapsList = (List<Map<String, Object>>) yamlMaps.get("sorcerers");
        if (sorcerersMapsList != null) {
            for (int i = 0; i < sorcerersMapsList.size(); i++) {
                Map<String, Object> sorcererMap = sorcerersMapsList.get(i);
                Sorcerer sorcerer = domainObjectFactory.createSorcerer(getString(sorcererMap, "name"),
                        getString(sorcererMap, "rank"));
                missionBuilder.sorcerer(sorcerer);
            }
        }
        List<Map<String, Object>> techniquesMapsList = (List<Map<String, Object>>) yamlMaps.get("techniques");
        if (techniquesMapsList != null) {
            for (int i = 0; i < techniquesMapsList.size(); i++) {
                Map<String, Object> techniqueMap = techniquesMapsList.get(i);
                Technique technique = domainObjectFactory.createTechnique(getString(techniqueMap, "name"),
                        getString(techniqueMap, "type"),
                        getString(techniqueMap, "owner"),
                        getString(techniqueMap, "damage"));
                missionBuilder.technique(technique);
            }
        }
        Map<String, Object> economicAssessmentMap = (Map<String, Object>) yamlMaps.get("economicAssessment");
        if (economicAssessmentMap != null) {
            EconomicAssessment economicAssessment = domainObjectFactory
                    .createEconomicAssessment(getString(economicAssessmentMap, "totalDamageCost"),
                            getString(economicAssessmentMap, "infrastructureDamage"),
                            getString(economicAssessmentMap, "transportDamage"),
                            getString(economicAssessmentMap, "commercialDamage"),
                            getString(economicAssessmentMap, "recoveryEstimateDays"),
                            getString(economicAssessmentMap, "insuranceCovered"));
            missionBuilder.economicAssessment(economicAssessment);
        }
        return missionBuilder.build();
    }

    @Override
    public boolean canBeParsedFromData(String data) {
        if (data == null || data.isEmpty()) {
            return false;
        }
        if (!data.contains(":")) {
            return false;
        }
        return data.trim().startsWith("missionId:");
    }

    @Override
    public boolean canBeParsedFromExtendtion(String extendtion) {
        return extendtion != null && (extendtion.trim().equalsIgnoreCase(".yaml") ||
                extendtion.trim().equalsIgnoreCase(".yml"));
    }

    private String getString(Map<String, Object> yamlMaps, String key) {
        Object value = yamlMaps.get(key);
        return value != null ? value.toString() : null;
    }

    private String getDate(Map<String, Object> yamlMaps, String key) {
        Object value = yamlMaps.get(key);
        if (value == null) {
            return null;
        }
        Date date = (Date) value;
        return date.toInstant().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private Long getLong(Map<String, Object> yamlMaps, String key) {
        Object value = yamlMaps.get(key);
        if (value == null) {
            return null;
        }
        try {
            return Long.parseLong(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
