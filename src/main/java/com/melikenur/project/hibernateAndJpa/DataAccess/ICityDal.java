package com.melikenur.project.hibernateAndJpa.DataAccess;
import com.melikenur.project.hibernateAndJpa.Entities.City;
import org.springframework.stereotype.Repository;

import java.util.List;

// Veri erişim katmanı için arayüz (DAL contract).
// Farklı veri erişim teknolojileri (Hibernate, JDBC vs.) bu arayüzü uygulayabilir.
public interface ICityDal {
    List<City> getAll();
    void add(City city);
    void update(City city);
    void delete(City city);
    City getById(int id);
}
