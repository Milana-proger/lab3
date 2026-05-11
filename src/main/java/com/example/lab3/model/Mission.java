package com.example.lab3.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Builder
@Table(name = "missions")
@NoArgsConstructor
@AllArgsConstructor
public class Mission {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "mission_id", nullable = false, unique = true)
    private String missionId;
    @Column(name = "date", nullable = false)
    private String date;
    @Column(name = "location", nullable = false)
    private String location;
    @Column(name = "outcome", nullable = false)
    private String outcome;
    @Column(name = "damage_cost")
    private Long damageCost;
    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "curse_id")
    private Curse curse;
    @Singular
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Sorcerer> sorcerers;
    @Singular
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Technique> techniques;
    @Column(name = "note")
    private String note;
    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "economic_assessment_id")
    private EconomicAssessment economicAssessment;
    @Singular
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<OperationTimeLine> operationTimeLines;
    @Singular
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<EnemyActivity> enemyActivities;
    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "civilian_impact_id")
    private CivilianImpact civilianImpact;
    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "environment_conditions_id")
    private EnvironmentConditions environmentConditions;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mission mission = (Mission) o;
        return Objects.equals(id, mission.id) && Objects.equals(missionId, mission.missionId) && Objects.equals(date, mission.date) && Objects.equals(location, mission.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, missionId, date, location);
    }

    @Override
    public String toString() {
        return "Mission{" +
                "id=" + id +
                ", missionId='" + missionId + '\'' +
                ", date='" + date + '\'' +
                ", location='" + location + '\'' +
                ", outcome='" + outcome + '\'' +
                ", damageCost=" + damageCost +
                ", curse=" + curse +
                ", sorcerers=" + sorcerers +
                ", techniques=" + techniques +
                ", note='" + note + '\'' +
                '}';
    }

    public void addSorcerer(Sorcerer sorcerer) {
        this.sorcerers.add(sorcerer);
    }

    public void addTechnique(Technique technique) {
        this.techniques.add(technique);
    }

}