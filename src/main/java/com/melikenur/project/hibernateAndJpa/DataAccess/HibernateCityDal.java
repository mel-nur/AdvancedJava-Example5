package com.melikenur.project.hibernateAndJpa.DataAccess;

import com.melikenur.project.hibernateAndJpa.Entities.City;
import jakarta.persistence.EntityManager;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
// JPA / Hibernate kullanılarak veri erişim (DAL) implementasyonu.
// Bu sınıf EntityManager üzerinden Hibernate Session alır ve CRUD işlemlerini gerçekleştirir.
@Repository
public class HibernateCityDal implements ICityDal{

    private EntityManager entityManager;

    @Autowired
    public HibernateCityDal(EntityManager entityManager){
        // EntityManager Spring tarafından enjekte edilir
        this.entityManager=entityManager;
    }
    // AOP / Transaction yönetimi için @Transactional anotasyonu kullanılabilir
    @Override
    @Transactional
    public List<City> getAll() {
        // Session açılır, HQL ile tüm City satırları çekilir
        Session session = entityManager.unwrap(Session.class);
        List<City> cities = session.createQuery("from City",City.class).getResultList();
        return cities;
    }

    @Override
    public void add(City city) {
        // Yeni veya varolan kaydı kaydeder (saveOrUpdate)
        Session session = entityManager.unwrap(Session.class);
        session.saveOrUpdate(city);
    }

    @Override
    public void update(City city) {
        // Güncelleme işlemi (saveOrUpdate kullanılmış)
        Session session = entityManager.unwrap(Session.class);
        session.saveOrUpdate(city);
    }

    @Override
    public void delete(City city) {
        // Önce veritabanından gerçek nesne getirilip sonra silinir
        Session session = entityManager.unwrap(Session.class);
        City cityToDelete = session.get(City.class, city.getId());
        session.delete(cityToDelete);
    }

    @Override
    public City getById(int id) {
        // Id ile City nesnesi getirilir
        Session session = entityManager.unwrap(Session.class);
        City city = session.get(City.class, id);
        return city;
    }

}
