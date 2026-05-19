package com.moviebooking.movie_booking.controller;

import com.moviebooking.movie_booking.model.Movie;
import com.moviebooking.movie_booking.model.Show;
import com.moviebooking.movie_booking.repository.ShowRepository;
import com.moviebooking.movie_booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private ShowRepository showRepository;

    @GetMapping("/movies")
    public String movies(Model model) {
        List<Movie> movies = movieService.getAllMovies();
        model.addAttribute("movies", movies);
        return "movies";
    }

    @GetMapping("/movies/{id}")
    public String movieDetail(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id).orElseThrow();
        List<Show> shows = showRepository.findByMovieId(id);
        model.addAttribute("movie", movie);
        model.addAttribute("shows", shows);
        return "movie-detail";
    }
}