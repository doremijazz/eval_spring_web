package fr.fms.SpringDistopiaMvc.business;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.BookingRepitory;
import fr.fms.SpringDistopiaMvc.entities.Booking;
import fr.fms.SpringDistopiaMvc.entities.Screening;
import fr.fms.SpringDistopiaMvc.entities.User;

@Service
public class BookingService {

    private final BookingRepitory bookingRepository;

    public BookingService(BookingRepitory bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public long countBookings() {
        return bookingRepository.count();
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public Optional<List<Booking>> getBookingByUserUsername(
            String username) {

        return bookingRepository.findByUserUsername(username);
    }

    public boolean deleteIfExists(Long id) {

        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public Optional<Booking> updateBooking(
            Long id,
            User user,
            Screening screening,
            int numberOfSeats) {

        return bookingRepository.findById(id).map(booking -> {

            booking.setUser(user);
            booking.setScreening(screening);
            booking.setNumberOfSeats(numberOfSeats);

            return bookingRepository.save(booking);
        });
    }
}
