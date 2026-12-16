package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findById(Long id);
    Optional<Movie> findByTitle(String titlte);
    Boolean existsByTitle(String title);
    void deleteByTitle(String title);
    List<Movie> findByCinemaIdAndTitle(Long id, String keyword);
    
}
