package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.Screening;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
    Optional<List<Screening>> findByMovieTitle(String title);
    Optional<List<Screening>> findByMovieTitleAndCinemaName(String title, String name);
    void deleteById(Long id);
}
