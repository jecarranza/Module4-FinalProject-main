package com.codegym.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(schema = "world", name = "city")
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name", length = 35)
    private String name;

    // Relación con Country usando code (PK de Country)
    @ManyToOne
    @JoinColumn(name = "country_code", referencedColumnName = "code")
    private Country country;

    @Column(name = "district", length = 20)
    private String district;

    @Column(name = "population")
    private Integer population;

}