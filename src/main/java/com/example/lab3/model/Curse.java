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
@Table(name = "curses")
@NoArgsConstructor
@AllArgsConstructor
public class Curse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "threat_level", nullable = false)
    private String threatLevel;
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public Curse(String name, String threatLevel) {
        this.name = name;
        this.threatLevel = threatLevel;
    }

    @Override
    public String toString() {
        return "Curse{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", threatLevel='" + threatLevel + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Curse curse = (Curse) o;
        return Objects.equals(id, curse.id) && Objects.equals(name, curse.name) && Objects.equals(threatLevel, curse.threatLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, threatLevel);
    }
}