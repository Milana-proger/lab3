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
@Table(name = "civilian_impacts")
@NoArgsConstructor
@AllArgsConstructor
public class CivilianImpact {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "evacuated")
    private Integer evacuated;
    @Column(name = "injured")
    private Integer injured;
    @Column(name = "missing")
    private Integer missing;
    @Column(name = "public_exposure_risk")
    private String publicExposureRisk;
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public CivilianImpact(Integer evacuated, Integer injured, Integer missing, String publicExposureRisk) {
        this.evacuated = evacuated;
        this.injured = injured;
        this.missing = missing;
        this.publicExposureRisk = publicExposureRisk;
    }

    @Override
    public String toString() {
        return "CivilianImpact{" +
                "id=" + id +
                ", evacuated=" + evacuated +
                ", injured=" + injured +
                ", missing=" + missing +
                ", publicExposureRisk='" + publicExposureRisk + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CivilianImpact that = (CivilianImpact) o;
        return Objects.equals(id, that.id) && Objects.equals(evacuated, that.evacuated) && Objects.equals(injured, that.injured) && Objects.equals(missing, that.missing);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, evacuated, injured, missing);
    }
}
