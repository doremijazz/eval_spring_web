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

    public BookingService (BookingRepitory bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    public Optional<Booking> getBookingById(Long id){
        return bookingRepository.findById(id);
    }

    public Optional<List<Booking>> getBookingByUserUsername(String username){
        return bookingRepository.findByUserUsername(username);
    }
    public boolean deleteIfExists(Long id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public Booking saveBooking(Booking booking){
        return bookingRepository.save(booking);
    }

    public Optional<Booking> updateBooking(Long id , User user, Screening screening, int number_of_seats){
        Optional<Booking> booking = bookingRepository.findById(id);

        return booking.map(existingBooking -> {
            existingBooking.setUser(user);
            existingBooking.setScreening(screening);
            existingBooking.setNumber_of_seats(number_of_seats);
            return bookingRepository.save(existingBooking);
        });
    }
}
