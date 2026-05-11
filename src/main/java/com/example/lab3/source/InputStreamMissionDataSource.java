package com.example.lab3.source;

import com.example.lab3.exception.MissionLoadException;

import javax.swing.text.AbstractDocument;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class InputStreamMissionDataSource implements MissionDataSourse<InputStream> {

    @Override
    public String load(InputStream path) throws MissionLoadException {
        StringBuilder stringBuilder = new StringBuilder();
        try(BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(path, StandardCharsets.UTF_8))) {
            String line = "";
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new MissionLoadException(e.getMessage());
        }
        return stringBuilder.toString();
    }
}
