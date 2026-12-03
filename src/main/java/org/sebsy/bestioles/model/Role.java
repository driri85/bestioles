package org.sebsy.bestioles.model;

import jakarta.persistence.*;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
public class Role {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;
    @Column(unique = true, nullable = false)
    private String label;
}