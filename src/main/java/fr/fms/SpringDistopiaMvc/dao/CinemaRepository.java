package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.Cinema;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    Optional<List<Cinema>> findByNameContains(String word);
    Optional<List<Cinema>> findByCityName(String city_name);
    Boolean existsByCityName(String city_name);
    Boolean existsByName(String name);
    void deleteByName(String name);
}
