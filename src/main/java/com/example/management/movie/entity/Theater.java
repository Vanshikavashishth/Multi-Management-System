package com.example.management.movie.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "movie_theater")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;

    @ManyToMany(mappedBy = "theaters")
    private Set<Movie> movies = new HashSet<>();

    @OneToMany(mappedBy = "theater")
    private List<Ticket> tickets = new ArrayList<>();
}
