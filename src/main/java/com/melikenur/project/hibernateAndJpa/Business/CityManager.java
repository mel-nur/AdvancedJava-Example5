package com.melikenur.project.hibernateAndJpa.Business;

import com.melikenur.project.hibernateAndJpa.DataAccess.ICityDal;
import com.melikenur.project.hibernateAndJpa.Entities.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
// Servis katmanı (business logic) uygulaması.
// Bu sınıf, veri erişim katmanından gelen ICityDal arayüzünü kullanarak
// şehir verileri üzerinde işlem yapar. @Transactional ile metotlar
// transactional (işlemsel) bağlamda çalışır; hata durumunda rollback sağlanır.
public class CityManager implements ICityService{

    private ICityDal cityDal;

    @Autowired
    public CityManager(ICityDal cityDal){
        // Constructor ile ICityDal (DAL) enjekte ediliyor
        this.cityDal=cityDal;
    }

    @Override
    @Transactional
    public List<City> getAll() {
        // Tüm şehirleri veri kaynağından alır
        return this.cityDal.getAll();
    }

    @Override
    @Transactional
    public void add(City city) {
        // Yeni bir şehir ekleme işi. Business doğrulamaları buraya eklenebilir.
        this.cityDal.add(city);
    }

    @Override
    @Transactional
    public void update(City city) {
        // Varolan şehrin güncellenmesi
        this.cityDal.update(city);
    }

    @Override
    @Transactional
    public void delete(City city) {
        // Şehir silme işlemi
        this.cityDal.delete(city);
    }

    @Override
    @Transactional
    public City getById(int id) {
        // Id ile tekil şehir getirir
        return this.cityDal.getById(id);
    }
}
