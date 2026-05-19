package com.moviebooking.movie_booking.service;

import com.moviebooking.movie_booking.model.Booking;
import com.moviebooking.movie_booking.model.Show;
import com.moviebooking.movie_booking.model.User;
import com.moviebooking.movie_booking.repository.BookingRepository;
import com.moviebooking.movie_booking.repository.ShowRepository;
import com.moviebooking.movie_booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private UserRepository userRepository;

    public Booking createBooking(Long userId, Long showId, String seats, Double amount) {
        User user = userRepository.findById(userId).orElseThrow();
        Show show = showRepository.findById(showId).orElseThrow();

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(seats);
        booking.setTotalAmount(amount);

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
}