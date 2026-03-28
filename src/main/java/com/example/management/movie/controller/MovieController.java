package com.example.management.movie.controller;

import com.example.management.movie.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/bookTicket")
    public String bookTicket(@RequestParam Long ticketId) {
        movieService.bookTicket(ticketId);
        return "Ticket " + ticketId + " has been booked.";
    }

    @GetMapping("/tickets/{movieId}")
    public List<String> fetchTickets(@PathVariable Long movieId) {
        return movieService.fetchTicketsByMovie(movieId).stream()
                .map(t -> "Seat: " + t.getSeatNumber() + " - Status: " + t.getStatus())
                .collect(Collectors.toList());
    }

    @GetMapping("/available/{movieId}/{theaterId}")
    public List<String> availableSeats(@PathVariable Long movieId, @PathVariable Long theaterId) {
        return movieService.displayAvailableSeats(movieId, theaterId).stream()
                .map(t -> "Seat: " + t.getSeatNumber())
                .collect(Collectors.toList());
    }
}
