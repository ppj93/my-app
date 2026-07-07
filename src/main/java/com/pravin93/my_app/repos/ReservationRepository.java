package com.pravin93.my_app.repos;

import com.pravin93.my_app.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
