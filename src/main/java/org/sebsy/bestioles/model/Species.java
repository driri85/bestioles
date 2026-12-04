package org.sebsy.bestioles.model;

import jakarta.persistence.*;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
public class Species{
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;
    @Column(name = "common_name", nullable = false, length = 50)
    private String commonName;
    protected Species() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    @Override
    public String toString() {
        return "Species{" +
                "id=" + id +
                ", commonName='" + commonName + '\'' +
                '}';
    }
}
