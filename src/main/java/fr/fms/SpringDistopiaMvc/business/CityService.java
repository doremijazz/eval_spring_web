package fr.fms.SpringDistopiaMvc.business;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.CityRepository;
import fr.fms.SpringDistopiaMvc.entities.City;

@Service
public class CityService {
    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository){
        this.cityRepository = cityRepository;
    }

    public List<City> getAllCities(){
        return cityRepository.findAll();
    }

    public Optional<City> getCityById(Long id){
        return cityRepository.findById(id);
    }

    public Optional<City> getByPostalCode(String postal_code){
        return cityRepository.findByPostal_code(postal_code);
    }

    public Optional<List<City>> getCityByNameContains(String word){
        return cityRepository.findByNameContains(word);
    }

    public Boolean deleteIfExists(String name){
        if (cityRepository.existByName(name)){
            cityRepository.DeleteByName(name);
            return true;
        }
        return false;
    }
    public City saveCity(City city){
        return cityRepository.save(city);
    }

    public Optional<City> updateCity(Long id, String name, String postal_code){
        Optional<City> city = cityRepository.findById(id);

         return city.map(existingCity -> {
            existingCity.setName(name);
            existingCity.setPostal_code(postal_code);
            return cityRepository.save(existingCity);
        });
    }
}
