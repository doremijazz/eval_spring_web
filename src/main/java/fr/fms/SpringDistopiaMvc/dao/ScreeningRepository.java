package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import fr.fms.SpringDistopiaMvc.entities.Screening;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
    Optional<List<Screening>> findByMovieTitle(String title);
    Optional<List<Screening>> findByMovieTitleAndCinemaName(String title, String name);
    void deleteById(Long id);

    @Query("""
        SELECT DISTINCT s.movie, s.cinema
        FROM Screening s
        """)
    List<Object[]> findDistinctMoviesAndCinemas();
    List<Screening> findByMovieIdAndCinemaId(Long movieId, Long cinemaId);
}
