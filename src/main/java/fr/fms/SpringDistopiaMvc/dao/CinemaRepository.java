package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.Cinema;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    Optional<List<Cinema>> findByNameContains(String word);
    boolean existsByAddress_City_Name(String name);
    List<Cinema> findByAddress_City_Name(String name);
    Boolean existsByName(String name);
    void deleteByName(String name);
    List<Cinema> findByAddressCityId(Long cityId);
    List<Cinema> findByAddressCityIdAndNameContainingIgnoreCase(Long cityId, String keyword);
}
