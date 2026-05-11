package com.example.lab3.controller;

import com.example.lab3.exception.MissionLoadException;
import com.example.lab3.model.Mission;
import com.example.lab3.service.MissionService;
import com.example.lab3.source.InputStreamMissionDataSource;
import com.example.lab3.source.MissionDataSourse;
import com.example.lab3.ui.MissionReportType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

import static com.example.lab3.ui.MissionReportType.DETAILED;

@Tag(name = "Работа с миссиями")
@RestController
@RequestMapping("/api/mission")
@RequiredArgsConstructor
public class MissionController {
    private final MissionService missionService;
    private final MissionDataSourse<InputStream> missionDataSourse = new InputStreamMissionDataSource();

    @Operation(summary = "Получить миссию по id")
    @GetMapping("/{id}")
    public ResponseEntity<Mission> getMission(@PathVariable UUID id) {
        Mission mission = missionService.getMission(id);
        return ResponseEntity.ok(mission);
    }

    @Operation(summary = "Получить все миссии")
    @GetMapping
    public ResponseEntity<List<Mission>> getMissions() {
        return ResponseEntity.ok(missionService.getMissions());
    }

    @Operation(summary = "Удалить миссию по id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteMission(@PathVariable UUID id) {
        if (missionService.deleteMission(id)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(true);
        }
        return ResponseEntity.ok(false);
    }

    @Operation(summary = "Загрузить миссию из файла")
    @PostMapping("/upload")
    public ResponseEntity<Mission> uploadMissionFromFile(@RequestParam("file") MultipartFile file) {
        String fileName = file.getOriginalFilename();
        if (fileName == null) {
            throw new IllegalArgumentException("Имя файла отсутствует!");
        }
        try {
            String data = missionDataSourse.load(file.getInputStream());
            Mission mission = missionService.saveMission(fileName, data);
            return ResponseEntity.status(HttpStatus.CREATED).body(mission);
        } catch (IOException e) {
            throw new MissionLoadException(e.getMessage());
        }
    }

    @Operation(summary = "Сгенерировать отчет")
    @GetMapping("/report/{id}")
    public ResponseEntity<byte[]> generateReport(@PathVariable UUID id, @Parameter(description = "Тип формируемого отчета",
            example = "DETAILED, SHORT") @RequestParam(value = "type", defaultValue = "DETAILED") String type) {
            String report = missionService.generateReport(id, type);
            byte[] byteReport = report.getBytes(StandardCharsets.UTF_8);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN);
            headers.setContentLength(byteReport.length);
            headers.setContentDispositionFormData("attachment", "mission_" + id + ".txt");
            return new ResponseEntity(byteReport, headers, HttpStatus.OK);
    }
}
