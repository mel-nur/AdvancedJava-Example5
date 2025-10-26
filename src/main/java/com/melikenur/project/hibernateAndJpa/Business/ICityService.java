package com.melikenur.project.hibernateAndJpa.Business;

import com.melikenur.project.hibernateAndJpa.Entities.City;

import java.util.List;

// Servis katmanı için arayüz (contract).
// Controller katmanı bu arayüzü kullanarak servis işlemlerini çağırır.
public interface ICityService {
    List<City> getAll();
    void add(City city);
    void update(City city);
    void delete(City city);
    City getById(int id);
}
