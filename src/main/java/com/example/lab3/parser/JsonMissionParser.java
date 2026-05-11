package com.example.lab3.parser;


import com.example.lab3.exception.MissionParserException;
import com.example.lab3.model.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class JsonMissionParser implements MissionParser {

    private DomainObjectFactory domainObjectFactory = new DomainObjectFactory();

    @Override
    public Mission parse(String data) throws MissionParserException {
        JsonObject root = JsonParser.parseString(data).getAsJsonObject();
        Mission.MissionBuilder missionBuilder = Mission.builder()
                .missionId(getValue("missionId", root))
                .date(getValue("date", root))
                .location(getValue("location", root))
                .outcome(getValue("outcome", root))
                .note(getValue("comment", root));
        try {
            Long longDamageCost = Long.parseLong(getValue("damageCost", root));
            missionBuilder.damageCost(longDamageCost);
        } catch (NumberFormatException e) {
            missionBuilder.damageCost(null);}
        if (root.has("curse") && !root.get("curse").isJsonNull()) {
            JsonObject jsonCurse = root.getAsJsonObject("curse");
            Curse curse = domainObjectFactory.createCurse(getValue("name", jsonCurse),
                    getValue("threatLevel", jsonCurse));
            missionBuilder.curse(curse);
        }
        if (root.has("sorcerers") && !root.get("sorcerers").isJsonNull()) {
            JsonArray sorcerersList = root.getAsJsonArray("sorcerers");
            for (int i = 0; i < sorcerersList.size(); i++) {
                JsonObject jsonSorcerer = sorcerersList.get(i).getAsJsonObject();
                Sorcerer sorcerer = domainObjectFactory.createSorcerer(getValue("name", jsonSorcerer),
                        getValue("rank", jsonSorcerer));
                missionBuilder.sorcerer(sorcerer);
            }
        }
        if (root.has("techniques") && !root.get("techniques").isJsonNull()) {
            JsonArray techniquesList = root.getAsJsonArray("techniques");
            for (int i = 0; i < techniquesList.size(); i++) {
                JsonObject jsonTechnique = techniquesList.get(i).getAsJsonObject();
                Technique technique = domainObjectFactory.createTechnique(getValue("name", jsonTechnique),
                        getValue("type", jsonTechnique),
                        getValue("owner", jsonTechnique),
                        getValue("damage", jsonTechnique));
                missionBuilder.technique(technique);
            }
        } return missionBuilder.build();
    }

    @Override
    public boolean canBeParsedFromData(String data) {
        String dataTrimmed = data.trim();
        return dataTrimmed.startsWith("{") && dataTrimmed.endsWith("}");
    }

    @Override
    public boolean canBeParsedFromExtendtion(String extendtion) {
        return extendtion != null && extendtion.trim().equalsIgnoreCase(".json");
    }

    private String getValue(String key, JsonObject jsonObject) {
        if (jsonObject.has(key)) {
            JsonElement jsonValue = jsonObject.get(key);
            if (!jsonValue.isJsonNull()) {
                return jsonValue.getAsString();
            }
        } return "";
    }
}
