package com.melikenur.project.hibernateAndJpa.restApi;

import com.melikenur.project.hibernateAndJpa.Business.ICityService;
import com.melikenur.project.hibernateAndJpa.Entities.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CityController {
    // REST API kontrolcüsü: HTTP isteklerini alır ve servis katmanını çağırır.
    // Base path: /api
    private ICityService cityService;

    @Autowired
    public CityController(ICityService cityService){
        // ICityService implementasyonu enjekte edilir
        this.cityService=cityService;
    }

    // GET /api/cities -> tüm şehirleri döndürür
    @GetMapping("/cities")
    public List<City> get(){
        return cityService.getAll();
    }

    // POST /api/update -> requestBody içindeki City nesnesiyle güncelleme yapar
    @PostMapping("/update")
    public void update(@RequestBody City city){
        cityService.update(city);
    }

    // POST /api/delete -> verilen City nesnesine göre silme yapar (id üzerinden)
    @PostMapping("/delete")
    public void delete(@RequestBody City city){
        cityService.delete(city);
    }

    // POST /api/add -> yeni şehir ekler
    @PostMapping("/add")
    public void add(@RequestBody City city){
        cityService.add(city);
    }

    // GET /api/cities/{id} -> id ile tekil şehir getirir
    @GetMapping("/cities/{id}")
    public City getById(@PathVariable int id){
        return cityService.getById(id);
    }

}
