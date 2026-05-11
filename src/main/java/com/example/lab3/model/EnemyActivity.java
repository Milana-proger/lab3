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
@Table(name = "enemies_activity")
@NoArgsConstructor
@AllArgsConstructor
public class EnemyActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "behavior_type")
    private String behaviorType;
    @Column(name = "target_priority")
    private String targetPriority;
    @Column(name = "attack_patterns")
    private String attackPatterns;
    @Column(name = "mobility")
    private String mobility;
    @Column(name = "escalation_risk")
    private String escalationRisk;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public EnemyActivity(String behaviorType, String targetPriority, String attackPatterns,
                         String mobility, String escalationRisk) {
        this.behaviorType = behaviorType;
        this.targetPriority = targetPriority;
        this.attackPatterns = attackPatterns;
        this.mobility = mobility;
        this.escalationRisk = escalationRisk;
    }

    @Override
    public String toString() {
        return "EnemyActivity{" +
                "id=" + id +
                ", behaviorType='" + behaviorType + '\'' +
                ", targetPriority='" + targetPriority + '\'' +
                ", attackPatterns='" + attackPatterns + '\'' +
                ", mobility='" + mobility + '\'' +
                ", escalationRisk='" + escalationRisk + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EnemyActivity that = (EnemyActivity) o;
        return Objects.equals(id, that.id) && Objects.equals(behaviorType, that.behaviorType) && Objects.equals(targetPriority, that.targetPriority) && Objects.equals(attackPatterns, that.attackPatterns) && Objects.equals(mobility, that.mobility) && Objects.equals(escalationRisk, that.escalationRisk);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, behaviorType, targetPriority, attackPatterns, mobility, escalationRisk);
    }
}
