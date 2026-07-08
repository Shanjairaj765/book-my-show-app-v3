package view;

import controller.BookingController;
import controller.MovieController;
import controller.OwnerController;

import model.Booking;
import model.Customer;
import model.Movie;
import model.Seat;
import model.Show;
import model.Theatre;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BookMyShowApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AppView view = new AppView();

       
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Leo", "Action", 164));
        movies.add(new Movie("Vikram", "Action", 174));
        movies.add(new Movie("Master", "Action", 179));

        
        Theatre theatre = new Theatre(
                "PVR Cinemas",
                "Chennai"
        );

        
        List<Show> shows = new ArrayList<>();

        shows.add(new Show(
                1, movies.get(0), theatre, "10:00 AM", 10
        ));

        shows.add(new Show(
                2, movies.get(0), theatre, "6:30 PM", 10
        ));

        shows.add(new Show(
                3, movies.get(1), theatre, "2:30 PM", 10
        ));

        shows.add(new Show(
                4, movies.get(2), theatre, "9:00 PM", 10
        ));

        
        OwnerController ownerController =
                new OwnerController(movies, shows);

        BookingController bookingController =
                new BookingController();

        boolean running = true;

        while (running) {

            System.out.println("\n==============================");
            System.out.println("       BOOK MY SHOW V3");
            System.out.println("==============================");
            System.out.println("1. Owner");
            System.out.println("2. Customer");
            System.out.println("3. Help Desk");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    ownerMenu(
                            sc,
                            ownerController,
                            movies,
                            shows,
                            theatre
                    );
                    break;

                case 2:
                    customerMenu(
                            sc,
                            view,
                            movies,
                            shows,
                            bookingController
                    );
                    break;

                case 3:
                    showHelpDesk();
                    break;

                case 4:
                    running = false;
                    System.out.println("Thank you for using Book My Show!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    
    public static void ownerMenu(
            Scanner sc,
            OwnerController ownerController,
            List<Movie> movies,
            List<Show> shows,
            Theatre theatre) {

        boolean ownerRunning = true;

        while (ownerRunning) {

            System.out.println("\n========== OWNER MENU ==========");
            System.out.println("1. View Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Add Show");
            System.out.println("4. Update Show Time");
            System.out.println("5. View Shows");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    ownerController.viewMovies();
                    break;

                case 2:
                    System.out.print("Enter movie title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();

                    System.out.print("Enter duration in minutes: ");
                    int duration = sc.nextInt();
                    sc.nextLine();

                    Movie movie =
                            new Movie(title, genre, duration);

                    ownerController.addMovie(movie);
                    break;

                case 3:
                    ownerController.viewMovies();

                    System.out.print("Choose movie number: ");
                    int movieNumber = sc.nextInt();
                    sc.nextLine();

                    if (movieNumber < 1 ||
                            movieNumber > movies.size()) {

                        System.out.println("Invalid movie number!");
                        break;
                    }

                    Movie selectedMovie =
                            movies.get(movieNumber - 1);

                    System.out.print("Enter show time: ");
                    String showTime = sc.nextLine();

                    System.out.print("Enter available seats: ");
                    int availableSeats = sc.nextInt();
                    sc.nextLine();

                    int showId = shows.size() + 1;

                    Show newShow = new Show(
                            showId,
                            selectedMovie,
                            theatre,
                            showTime,
                            availableSeats
                    );

                    ownerController.addShow(newShow);
                    break;

                case 4:
                    ownerController.viewShows();

                    System.out.print("Enter show ID: ");
                    int showIdToUpdate = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new show time: ");
                    String newTime = sc.nextLine();

                    ownerController.updateShowTime(showIdToUpdate, newTime);
                    break;

                case 5:
                    ownerController.viewShows();
                    break;

                case 6:
                    ownerRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    
    public static void customerMenu(
            Scanner sc,
            AppView view,
            List<Movie> movies,
            List<Show> shows,
            BookingController bookingController) {

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        Customer customer = new Customer(name, email);

        MovieController movieController =
                new MovieController(movies, shows);

        view.showAvailableMovies(movies);

        System.out.print("\nEnter movie name: ");
        String movieName = sc.nextLine();

        Movie selectedMovie =
                movieController.searchMovies(movieName);

        if (selectedMovie == null) {
            view.showError("Movie not found.");
            return;
        }

        List<Show> availableShows = movieController.displayShows(selectedMovie);

        if (availableShows.isEmpty()) {
            view.showError("No shows available for this movie.");
            return;
        }

        view.showAvailableShows(availableShows);

        System.out.print("\nChoose show number: ");
        int showChoice = sc.nextInt();
        sc.nextLine();

        if (showChoice < 1 || showChoice > availableShows.size()) {

            view.showError("Invalid show choice.");
            return;
        }

        Show selectedShow = availableShows.get(showChoice - 1);

        
        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= selectedShow.getAvailableSeats(); i++) {

            seats.add(new Seat("A" + i, 250.0));
        }

        view.showSeatMap(seats);

        System.out.print("\nHow many seats do you want? ");
        int numberOfSeats = sc.nextInt();
        sc.nextLine();

        List<Seat> selectedSeats = new ArrayList<>();

        for (int i = 1; i <= numberOfSeats; i++) {

            System.out.print("Enter seat number " + i + ": ");

            String seatNumber = sc.nextLine();

            Seat foundSeat = null;

            for (Seat seat : seats) {

                if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {

                    foundSeat = seat;
                    break;
                }
            }

            if (foundSeat == null || foundSeat.isBooked()) {

                view.showError("Seat is not available.");
                return;
            }

            if (selectedSeats.contains(foundSeat)) {

                view.showError("Same seat selected twice.");
                return;
            }

            selectedSeats.add(foundSeat);
        }

        Booking booking = bookingController.processBooking(customer,selectedShow,selectedSeats);

        if (booking == null) {
            view.showError("Booking failed.");
        } else {
            view.showBookingConfirmation(booking);
        }
    }

    
    public static void showHelpDesk() {

        System.out.println("\n========== HELP DESK ==========");
        System.out.println(
                "Customer: Choose a movie, show and seats to book."
        );
        System.out.println(
                "Owner: Add movies, add shows and update show timings."
        );
        System.out.println(
                "Owner changes are immediately visible to customers."
        );
    }
}