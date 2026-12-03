package org.sebsy.bestioles.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
public class Person{
    @Id@GeneratedValue(strategy = IDENTITY) private Integer id;
    private String firstname, lastname;
    private Integer age;
    @Column(unique = true) private String login;
    private String mdp;
    private boolean active = true;
    @ManyToMany
    private Set<Animal> animals = new HashSet<>();
}


