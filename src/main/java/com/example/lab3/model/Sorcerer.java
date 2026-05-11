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
@Table(name = "sorcerers")
@NoArgsConstructor
@AllArgsConstructor
public class Sorcerer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "rank", nullable = false)
    private String rank;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public Sorcerer(String name, String rank) {
        this.name = name;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Sorcerer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rank='" + rank + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sorcerer sorcerer = (Sorcerer) o;
        return Objects.equals(id, sorcerer.id) && Objects.equals(name, sorcerer.name) && Objects.equals(rank, sorcerer.rank);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, rank);
    }
}
