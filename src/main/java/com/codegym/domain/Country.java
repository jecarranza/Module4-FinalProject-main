package com.codegym.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(schema = "world", name = "country")
public class Country {

    // El PK original en la base world es 'code' de 3 caracteres
    @Id
    @Column(name = "code", length = 3) // CHAR(3) en MySQL
    private String code;

    @Column(name = "code_2", length = 2)
    private String alternativeCode;

    @Column(name = "name", length = 52)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "continent")
    private Continent continent;

    @Column(name = "region", length = 26)
    private String region;

    @Column(name = "surface_area")
    private BigDecimal surfaceArea;

    @Column(name = "indep_year")
    private Short independenceYear;

    @Column(name = "population")
    private Integer population;

    @Column(name = "life_expectancy")
    private BigDecimal lifeExpectancy;

    @Column(name = "gnp")
    private BigDecimal GNP;

    @Column(name = "gnpo_id")
    private BigDecimal GNPOId;

    @Column(name = "local_name", length = 45)
    private String localName;

    @Column(name = "government_form", length = 45)
    private String governmentForm;

    @Column(name = "head_of_state", length = 60)
    private String headOfState;

    // Capital es un City, referencia opcional
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "capital") // FK hacia city.id
    private City capital;

    // Idiomas del país
    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "country_id") // FK en countrylanguage.code
    private Set<CountryLanguage> languages;

}