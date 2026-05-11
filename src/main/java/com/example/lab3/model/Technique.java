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
@Table(name = "techniques")
@NoArgsConstructor
@AllArgsConstructor
public class Technique {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "type", nullable = false)
    private String type;
    @Column(name = "owner", nullable = false)
    private String owner;
    @Column(name = "damage")
    private Long damage;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public Technique(String name, String type, String owner, Long damage) {
        this.name = name;
        this.type = type;
        this.owner = owner;
        this.damage = damage;
    }

    @Override
    public String toString() {
        return "Technique{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", owner='" + owner + '\'' +
                ", damage=" + damage +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Technique technique = (Technique) o;
        return Objects.equals(id, technique.id) && Objects.equals(name, technique.name) && Objects.equals(type, technique.type) && Objects.equals(owner, technique.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, owner);
    }
}
