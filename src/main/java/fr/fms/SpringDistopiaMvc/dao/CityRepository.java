package fr.fms.SpringDistopiaMvc.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.City;
import java.util.List;


public interface CityRepository extends JpaRepository<City, Long> {
    Optional<City> findById(Long id);
    Optional<List<City>> findByNameContains(String word);
    Optional<City> findByPostalCode(String postalCode);
    Boolean existsByName(String name);
    void deleteByName(String name);
}
