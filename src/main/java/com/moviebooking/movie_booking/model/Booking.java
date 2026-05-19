package com.moviebooking.movie_booking.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    private String seats;
    private Double totalAmount;
    private String paymentStatus = "PENDING";
    private String razorpayOrderId;
    private LocalDateTime bookingDate = LocalDateTime.now();
}