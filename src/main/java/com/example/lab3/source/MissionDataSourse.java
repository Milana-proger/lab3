package com.example.lab3.source;


import com.example.lab3.exception.MissionLoadException;

public interface MissionDataSourse<I> {
    String load(I path) throws MissionLoadException;
}