package fr.fms.SpringDistopiaMvc.business;

import fr.fms.SpringDistopiaMvc.dao.CityRepository;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.CinemaRepository;
import fr.fms.SpringDistopiaMvc.entities.Address;
import fr.fms.SpringDistopiaMvc.entities.Cinema;

@Service
public class CinemaService {
    private final CityRepository cityRepository;
    private final CinemaRepository cinemaRepository;

    public CinemaService(CinemaRepository cinemaRepository, CityRepository cityRepository){
        this.cinemaRepository = cinemaRepository;
        this.cityRepository = cityRepository;
    }

    public Optional<List<Cinema>> getCinemaByNameConatains(String word){
        return cinemaRepository.findByNameContains(word);
    }

    public List<Cinema> getCinemasByCityName(String cityName) {
    return cinemaRepository.findByAddress_City_Name(cityName);
    }

    public boolean existsByCityName(String cityName) {
        return cinemaRepository.existsByAddress_City_Name(cityName);
    }

    public Boolean deleteIfExist(String name){
        if (cinemaRepository.existsByName(name)){
            cinemaRepository.deleteByName(name);
            return true;
        }
        return false;
    }
    public Cinema saveCinema(Cinema cinema){
        return cinemaRepository.save(cinema);
    }
    public Optional<Cinema> updateCinema(Long id, String name, Address address){
        Optional<Cinema> cinema = cinemaRepository.findById(id);

        return cinema.map(existingCinema -> {
            existingCinema.setName(name);
            existingCinema.setAddress(address);
            return cinemaRepository.save(existingCinema);
        });
    }

    public List<Cinema> getByCityId(Long cityId) {
        return cinemaRepository.findByAddressCityId(cityId);
    }

    public Optional<Cinema> getById(Long id) {
        return cinemaRepository.findById(id);
    }

    public List<Cinema> getByCityIdAndName(Long cityId, String keyword) {

        return cinemaRepository
                .findByAddressCityIdAndNameContainingIgnoreCase(
                        cityId, keyword
                );
    }
    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }

    public long countCinemas() {
        return cinemaRepository.count();
    }

    public boolean deleteCinemaById(Long id) {

        if (cinemaRepository.existsById(id)) {
            cinemaRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
