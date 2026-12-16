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
}
