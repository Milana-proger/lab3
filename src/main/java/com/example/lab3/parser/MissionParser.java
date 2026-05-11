package com.example.lab3.parser;


import com.example.lab3.exception.MissionParserException;
import com.example.lab3.model.Mission;

public interface MissionParser {
    Mission parse(String data) throws MissionParserException;
    boolean canBeParsedFromData(String data);
    boolean canBeParsedFromExtendtion(String extendtion);
}
