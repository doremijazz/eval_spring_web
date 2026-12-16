package fr.fms.SpringDistopiaMvc.business;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.CityRepository;
import fr.fms.SpringDistopiaMvc.entities.City;
import jakarta.transaction.Transactional;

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
        return cityRepository.findByPostalCode(postal_code);
    }

    public List<City> getCityByNameContains(String word){
        return cityRepository.findByNameContains(word);
    }

    @Transactional
    public Boolean deleteIfExists(String name){
        if (cityRepository.existsByName(name)){
            cityRepository.deleteByName(name);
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
            existingCity.setPostalCode(postal_code);
            return cityRepository.save(existingCity);
        });
    }
    public long countCities() {
        return cityRepository.count();
    }

    public boolean deleteCityById(Long id) {
        if (cityRepository.existsById(id)) {
            cityRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
