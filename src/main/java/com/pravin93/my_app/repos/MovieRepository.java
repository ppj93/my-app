package com.pravin93.my_app.repos;

import com.pravin93.my_app.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MovieRepository extends JpaRepository<Movie, Long> {
}
