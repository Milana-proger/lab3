package com.example.lab3.repository;

import com.example.lab3.model.Mission;
import com.example.lab3.model.Sorcerer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SorcererRepository extends JpaRepository<Sorcerer, UUID> {
    Optional<Sorcerer> findByMission(Mission mission);
    Optional<Sorcerer> findByMissionId(UUID missionId);
}
