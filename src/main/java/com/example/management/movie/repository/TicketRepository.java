package com.example.management.movie.repository;

import com.example.management.movie.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByMovieId(Long movieId);

    List<Ticket> findByMovieIdAndTheaterIdAndStatus(Long movieId, Long theaterId, String status);
}
