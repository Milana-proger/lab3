package com.example.lab3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "economic_assessments")
@NoArgsConstructor
@AllArgsConstructor
public class EconomicAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "total_damage_cost")
    private Long totalDamageCost;
    @Column(name = "infrastructure_damage")
    private Long infrastructureDamage;
    @Column(name = "transport_damage")
    private Long transportDamage;
    @Column(name = "commercial_damage")
    private Long commercialDamage;
    @Column(name = "recovery_estimate_days")
    private Integer recoveryEstimateDays;
    @Column(name = "insurance_covered")
    private Boolean insuranceCovered;
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public EconomicAssessment(Long totalDamageCost, Long infrastructureDamage, Long transportDamage,
                              Long commercialDamage, Integer recoveryEstimateDays, Boolean insuranceCovered) {
        this.totalDamageCost = totalDamageCost;
        this.infrastructureDamage = infrastructureDamage;
        this.transportDamage = transportDamage;
        this.commercialDamage = commercialDamage;
        this.recoveryEstimateDays = recoveryEstimateDays;
        this.insuranceCovered = insuranceCovered;
    }

    @Override
    public String toString() {
        return "EconomicAssessment{" +
                "totalDamageCost=" + totalDamageCost +
                ", infrastructureDamage=" + infrastructureDamage +
                ", transportDamage=" + transportDamage +
                ", commercialDamage=" + commercialDamage +
                ", recoveryEstimateDays=" + recoveryEstimateDays +
                ", insuranceCovered=" + insuranceCovered +
                ", id=" + id +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EconomicAssessment that = (EconomicAssessment) o;
        return Objects.equals(id, that.id) && Objects.equals(totalDamageCost, that.totalDamageCost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, totalDamageCost);
    }
}
