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
@Table(name = "environment_conditions")
@NoArgsConstructor
@AllArgsConstructor
public class EnvironmentConditions {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "weather")
    private String weather;
    @Column(name = "time_of_day")
    private String timeOfDay;
    @Column(name = "visibility")
    private String visibility;
    @Column(name = "cursed_energy_density")
    private Integer cursedEnergyDensity;
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;

    public EnvironmentConditions(String weather, String timeOfDay, String visibility, Integer cursedEnergyDensity) {
        this.weather = weather;
        this.timeOfDay = timeOfDay;
        this.visibility = visibility;
        this.cursedEnergyDensity = cursedEnergyDensity;
    }

    @Override
    public String toString() {
        return "EnvironmentConditions{" +
                "id=" + id +
                ", weather='" + weather + '\'' +
                ", timeOfDay='" + timeOfDay + '\'' +
                ", visibility='" + visibility + '\'' +
                ", cursedEnergyDensity=" + cursedEnergyDensity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EnvironmentConditions that = (EnvironmentConditions) o;
        return Objects.equals(id, that.id) && Objects.equals(weather, that.weather) && Objects.equals(timeOfDay, that.timeOfDay) && Objects.equals(visibility, that.visibility);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, weather, timeOfDay, visibility);
    }
}