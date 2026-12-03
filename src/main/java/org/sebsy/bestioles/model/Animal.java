package org.sebsy.bestioles.model;

import jakarta.persistence.*;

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
    @ManyToOne(optional = false, fetch = LAZY)
    private Species species;
}

