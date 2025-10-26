package com.melikenur.project.hibernateAndJpa.Entities;

import jakarta.persistence.*;

@Entity
@Table(name="city")
public class City {

    // Bu sınıf veritabanındaki "city" tablosuna karşılık gelen Entity'dir.
    // JPA anotasyonları ile kolon eşlemeleri yapılmıştır.
    @Id
    @Column(name="ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="name")
    private String name;

    @Column(name="countrycode")
    private String countryCode;

    @Column(name="district")
    private String district;

    @Column(name="population")
    private int population;

    // Varsayılan no-arg constructor JPA gereksinimidir
    public City(){}

    // Tüm alanları setleyen constructor (isteğe bağlı)
    public City(int id, String name, String countryCode, String district, int population){
        super();
        this.id=id;
        this.name=name;
        this.countryCode=countryCode;
        this.district=district;
        this.population=population;
    }

    // Getter / Setter metotları — bu metotlar JPA tarafından veya servis/controlller katmanı tarafından kullanılır
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }
}
