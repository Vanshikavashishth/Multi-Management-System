package com.example.management.movie.service;

import com.example.management.movie.entity.Movie;
import com.example.management.movie.entity.Theater;
import com.example.management.movie.entity.Ticket;
import com.example.management.movie.repository.MovieRepository;
import com.example.management.movie.repository.TheaterRepository;
import com.example.management.movie.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final TicketRepository ticketRepository;

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public Theater addTheater(Theater theater) {
        return theaterRepository.save(theater);
    }

    @Transactional
    public Ticket bookTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if ("BOOKED".equalsIgnoreCase(ticket.getStatus())) {
            throw new RuntimeException("Ticket already booked");
        }

        ticket.setStatus("BOOKED");
        return ticketRepository.save(ticket);
    }

    public List<Ticket> fetchTicketsByMovie(Long movieId) {
        return ticketRepository.findByMovieId(movieId);
    }

    public List<Ticket> displayAvailableSeats(Long movieId, Long theaterId) {
        return ticketRepository.findByMovieIdAndTheaterIdAndStatus(movieId, theaterId, "AVAILABLE");
    }
}
