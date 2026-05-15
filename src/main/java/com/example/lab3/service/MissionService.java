package com.example.lab3.service;

import com.example.lab3.analysis.MissionAnalyzer;
import com.example.lab3.exception.MissionLoadException;
import com.example.lab3.exception.MissionNotFoundException;
import com.example.lab3.model.Mission;
import com.example.lab3.parser.MissionParser;
import com.example.lab3.parser.MissionParserFactory;
import com.example.lab3.repository.MissionRepository;
import com.example.lab3.ui.MissionReportStrategy;
import com.example.lab3.ui.MissionReportType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MissionService {
    private final MissionRepository missionRepository;
    private final MissionParserFactory missionParserFactory;
    private final MissionAnalyzer missionAnalyzer;

    public Mission getMission(UUID id) {
        if (id != null) {
            Optional<Mission> missionOptional = missionRepository.findById(id);
            if (missionOptional.isEmpty()) {
                throw new MissionNotFoundException("Миссия с id " + id + " не найдена!");
            }
            return missionOptional.get();
        }
        throw new IllegalArgumentException("Id не может быть пустым!");
    }

    public Mission getMission(String missionId) {
        if (missionId != null) {
            Optional<Mission> missionOptional = missionRepository.findByMissionId(missionId);
            if (missionOptional.isEmpty()) {
                throw new MissionNotFoundException("Миссия с missionId " + missionId + " не найдена!");
            }
            return missionOptional.get();
        }
        throw new IllegalArgumentException("MissionId не может быть пустым!");
    }

    public List<Mission> getMissions() {
        return missionRepository.findAll();
    }

    public Mission saveMission(Mission mission) {
        if (mission!=null) {
            if (mission.getMissionId() != null && missionRepository.existsByMissionId(mission.getMissionId())) {
                throw new MissionNotFoundException("Миссия с id " + mission.getMissionId() + " уже существует!");
            }
            if (mission.getCurse()!=null) {
                mission.getCurse().setMission(mission);
            }
            if (mission.getEconomicAssessment()!=null) {
                mission.getEconomicAssessment().setMission(mission);
            }
            if (mission.getCivilianImpact()!=null) {
                mission.getCivilianImpact().setMission(mission);
            }
            if (mission.getEnvironmentConditions()!=null) {
                mission.getEnvironmentConditions().setMission(mission);
            }
            if (mission.getSorcerers()!=null) {
                mission.getSorcerers().forEach(s -> s.setMission(mission));
            }
            if (mission.getTechniques()!=null) {
                mission.getTechniques().forEach(s -> s.setMission(mission));
            }
            if (mission.getOperationTimeLines()!=null) {
                mission.getOperationTimeLines().forEach(s -> s.setMission(mission));
            }
            if (mission.getEnemyActivities()!=null) {
                mission.getEnemyActivities().forEach(s -> s.setMission(mission));
            }
            return missionRepository.save(mission);
        }
        throw new MissionNotFoundException("Миссия для сохранения не может быть пустой!");
    }

    public Mission saveMission(String fileName, String data) {
        MissionParser missionParser = missionParserFactory.getMissionParserFromFileName(fileName);
        if (missionParser.canBeParsedFromData(data)) {
            Mission mission = missionParser.parse(data);
            return this.saveMission(mission);
        } else {
            missionParser = missionParserFactory.getMissionParserFromData(data);
            if (missionParser.canBeParsedFromData(data)) {
                Mission mission = missionParser.parse(data);
                return this.saveMission(mission);
            } throw new MissionLoadException("Не удалось распарсить миссию!");
        }
    }

    public Mission updateMission(UUID id, Mission mission) {
        if (id == null) {
            throw new IllegalArgumentException("Id миссии не может быть пустым!");
        }
        if (mission == null) {
            throw new MissionNotFoundException("Миссия для сохранения не может быть пустой!");
        }
        if (missionRepository.existsById(id)) {
            mission.setId(id);
            return missionRepository.save(mission);
        }
        throw new MissionNotFoundException("Миссии с id " + id + " не существует!");
    }

    public boolean deleteMission(UUID id) {
        if (id == null) {
            return false;
        }
        if (missionRepository.existsById(id)) {
            missionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean deleteMission(String missionId) {
        if (missionId == null) {
            return false;
        }
        if (missionRepository.existsByMissionId(missionId)) {
            missionRepository.deleteByMissionId(missionId);
            return true;
        }
        return false;
    }

    public String generateReport(UUID id, String type) {
        Mission mission = this.getMission(id);
        MissionReportStrategy strategy = MissionReportType.valueOf(type.toUpperCase()).getStrategy();
        missionAnalyzer.setMissionReportStrategy(strategy);
        missionAnalyzer.addMissionToAnalyze(mission);
        String result = missionAnalyzer.analyze();
        missionAnalyzer.resetAnalyzer();
        return result;
    }
}
