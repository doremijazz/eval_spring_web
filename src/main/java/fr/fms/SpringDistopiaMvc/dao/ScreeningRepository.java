package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
    @Query(
        value = """
            SELECT DISTINCT s.movie, s.cinema
            FROM Screening s
            ORDER BY s.movie.title, s.cinema.name
            """,
        countQuery = """
            SELECT COUNT(DISTINCT CONCAT(s.movie.id, ':', s.cinema.id))
            FROM Screening s
            """
    )
    Page<Object[]> findDistinctMoviesAndCinemas(Pageable pageable);

    // Séances : liste des séances d'un film dans un cinéma
    List<Screening> findByMovieIdAndCinemaIdOrderByDateTimeAsc(
        Long movieId,
        Long cinemaId
    );
}
