package org.sebsy.bestioles.model;

import jakarta.persistence.*;

import java.time.LocalDate;

import static jakarta.persistence.FetchType.LAZY;
import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
public class Animal{
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(length = 1)
    private Sex sex;
    private String color;
    private LocalDate vaccine;
    @ManyToOne(optional = false, fetch = LAZY)
    private Species species;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public LocalDate getVaccine() {
        return vaccine;
    }

    public void setVaccine(LocalDate vaccine) {
        this.vaccine = vaccine;
    }

    public Species getSpecies() {
        return species;
    }

    public void setSpecies(Species species) {
        this.species = species;
    }

    public void modifier(String name, Sex sex, String color, Species species) {
        this.name = name;
        this.sex = sex;
        this.color = color;
        this.species = species;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sex=" + sex +
                ", color='" + color + '\'' +
                ", vaccine=" + vaccine +
                ", species=" + (org.hibernate.Hibernate.isInitialized(species) ? species : "<lazy>") +
                '}';
    }
}

