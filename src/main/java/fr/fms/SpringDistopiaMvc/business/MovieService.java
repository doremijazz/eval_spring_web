package fr.fms.SpringDistopiaMvc.business;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.MovieRepository;
import fr.fms.SpringDistopiaMvc.entities.Movie;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public Optional<Movie> getMovieById(Long id){
        return movieRepository.findById(id);
    }

    public Optional<Movie> getMovieByTitle(String title){
        return movieRepository.findByTitle(title);
    }

    public Boolean deleteIfExists(String title){
        if (movieRepository.existsByTitle(title)){
            movieRepository.deleteByTitle(title);
            return true;
        }
        return false;
    }

    public List<Movie> getByCinemaIdAndTitle(Long id, String keyword) {
        return movieRepository.findByCinemaIdAndTitle(id, keyword);
    }
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public long countMovies() {
        return movieRepository.count();
    }

    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public boolean deleteMovieById(Long id) {

        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Optional<Movie> updateMovie(
            Long id,
            String title,
            String description,
            int duration) {

        return movieRepository.findById(id)
            .map(existingMovie -> {

                existingMovie.setTitle(title);
                existingMovie.setDescription(description);
                existingMovie.setDuration(duration);

                return movieRepository.save(existingMovie);
            });
    }
}
