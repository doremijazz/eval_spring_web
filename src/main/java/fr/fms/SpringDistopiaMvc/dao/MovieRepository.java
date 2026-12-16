package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.fms.SpringDistopiaMvc.entities.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Optional<Movie> findById(Long id);
    Optional<Movie> findByTitle(String titlte);
    Boolean existsByTitle(String title);
    void deleteByTitle(String title);
    @Query("""
        SELECT DISTINCT s.movie
        FROM Screening s
        WHERE s.cinema.id = :cinemaId
        AND LOWER(s.movie.title)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    List<Movie> findByCinemaIdAndTitle(
            @Param("cinemaId") Long cinemaId,
            @Param("keyword") String keyword);
    
}
