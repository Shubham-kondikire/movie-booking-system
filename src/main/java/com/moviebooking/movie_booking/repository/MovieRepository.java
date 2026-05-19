package com.moviebooking.movie_booking.repository;

import com.moviebooking.movie_booking.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenre(String genre);

    List<Movie> findByTitleContaining(String title);
}