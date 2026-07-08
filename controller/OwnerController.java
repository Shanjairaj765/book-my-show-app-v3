package controller;

import model.Movie;
import model.Show;
import model.Theatre;

import java.util.List;

public class OwnerController {

    private List<Movie> movies;
    private List<Show> shows;

    public OwnerController(List<Movie> movies, List<Show> shows) {
        this.movies = movies;
        this.shows = shows;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
        System.out.println("Movie added successfully!");
    }

    public void addShow(Show show) {
        shows.add(show);
        System.out.println("Show added successfully!");
    }

    public void updateShowTime(int showId, String newTime) {

        for (Show show : shows) {

            if (show.getShowId() == showId) {
                show.setShowTime(newTime);

                System.out.println("Show time updated successfully!");
                return;
            }
        }

        System.out.println("Show not found!");
    }

    public void viewMovies() {

        System.out.println("\n===== AVAILABLE MOVIES =====");

        for (Movie movie : movies) {
            movie.getDetails();
            System.out.println();
        }
    }

    public void viewShows() {

        System.out.println("\n===== AVAILABLE SHOWS =====");

        for (Show show : shows) {
            System.out.println("Show ID: " + show.getShowId());
            System.out.println("Movie: " + show.getMovie().getTitle());
            System.out.println("Theatre: " + show.getTheatre().getName());
            System.out.println("Time: " + show.getShowTime());
            System.out.println("Available Seats: " + show.getAvailableSeats());
            System.out.println();
        }
    }
}