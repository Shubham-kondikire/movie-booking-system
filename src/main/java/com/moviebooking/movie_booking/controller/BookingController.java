package com.moviebooking.movie_booking.controller;

import com.moviebooking.movie_booking.model.Booking;
import com.moviebooking.movie_booking.model.Show;
import com.moviebooking.movie_booking.model.User;
import com.moviebooking.movie_booking.repository.ShowRepository;
import com.moviebooking.movie_booking.repository.UserRepository;
import com.moviebooking.movie_booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/booking/{showId}")
    public String bookingPage(@PathVariable Long showId, Model model) {
        Show show = showRepository.findById(showId).orElseThrow();
        model.addAttribute("show", show);
        return "booking";
    }

    @PostMapping("/booking/confirm")
    public String confirmBooking(
            @RequestParam Long showId,
            @RequestParam String seats,
            @RequestParam Double amount,
            Authentication authentication,
            Model model) {
        User user = userRepository.findByEmail(authentication.getName()).orElseThrow();
        Booking booking = bookingService.createBooking(user.getId(), showId, seats, amount);
        model.addAttribute("booking", booking);
        return "booking-confirm";
    }

    @GetMapping("/my-bookings")
    public String myBookings(Authentication authentication, Model model) {
        User user = userRepository.findByEmail(authentication.getName()).orElseThrow();
        List<Booking> bookings = bookingService.getUserBookings(user.getId());
        model.addAttribute("bookings", bookings);
        return "my-bookings";
    }
}