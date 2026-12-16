package fr.fms.SpringDistopiaMvc.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.ScreeningRepository;
import fr.fms.SpringDistopiaMvc.entities.Cinema;
import fr.fms.SpringDistopiaMvc.entities.Movie;
import fr.fms.SpringDistopiaMvc.entities.Screening;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ScreeningService {
    private final ScreeningRepository screeningRepository;

    public ScreeningService(ScreeningRepository screeningRepository){
        this.screeningRepository = screeningRepository;
    }

    public Optional<List<Screening>> getScreeningByMovieTitle(String title){
        return screeningRepository.findByMovieTitle(title);
    }

    public Optional<List<Screening>> getSCreeningByMovieTitleAndCinemaName(String title, String name){
        return screeningRepository.findByMovieTitleAndCinemaName(title, name);
    }

    public Boolean deleteIfExists(Long id){
        if (screeningRepository.existsById(id)){
            screeningRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Screening saveScreening(Screening screening){
        return screeningRepository.save(screening);
    }

    public Optional<Screening> updateScreening(Long id, LocalDateTime date_time, Movie movie, Cinema cinema){
        Optional<Screening> screening = screeningRepository.findById(id);

        return screening.map(existingscreening -> {
            existingscreening.setDateTime(date_time);
            existingscreening.setMovie(movie);
            existingscreening.setCinema(cinema);
            return screeningRepository.save(existingscreening);
        });
    }

    public List<Object[]> getDistinctMoviesAndCinemas() {
        return screeningRepository.findDistinctMoviesAndCinemas();
    }

    public Page<Object[]> getDistinctMoviesAndCinemas(
            Pageable pageable) {

        return screeningRepository
            .findDistinctMoviesAndCinemas(pageable);
    }
    public Optional<Screening> getById(Long id) {
        return screeningRepository.findById(id);
    }

    public List<Screening> getByMovieAndCinema(
            Long movieId,
            Long cinemaId) {

        return screeningRepository
            .findByMovieIdAndCinemaIdOrderByDateTimeAsc(
                movieId, cinemaId
            );
    }
    public List<Screening> getAllScreenings() {
        return screeningRepository.findAll();
    }

    public long countScreenings() {
        return screeningRepository.count();
    }

}
