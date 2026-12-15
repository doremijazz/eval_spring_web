package fr.fms.SpringDistopiaMvc.dao;

import fr.fms.SpringDistopiaMvc.entities.Booking;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface BookingRepitory extends JpaRepository<Booking, Long> {
    Optional<Booking> findById(Long id);
    Optional<List<Booking>> findByUserUsername(String username);
    void deleteById(Long id);

}
