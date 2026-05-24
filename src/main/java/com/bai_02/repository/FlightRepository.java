package com.bai_02.repository;

import com.bai_02.entity.Flight;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FlightRepository
        extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Flight f
        SET f.availableSeats = f.availableSeats - 1
        WHERE f.flightNumber = :flightNumber
        AND f.availableSeats > 0
    """)
    int decreaseSeat(@Param("flightNumber") String flightNumber);
}
