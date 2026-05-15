package com.example.lab3.repository;

import com.example.lab3.model.Mission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MissionRepository extends JpaRepository<Mission, UUID> { // с помощью этой строки заменяются большинство запросов в бд, не писать в ручную. spring сам создаст все запросы и подключения

    Optional<Mission> findByMissionId(String missionId); // запрос на поиск миссии по ее missionId
    boolean existsByMissionId(String missionId);
    void deleteByMissionId(String missionId);
}
