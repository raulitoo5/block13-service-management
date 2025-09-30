package org.example.springcloud13.trip.infraestructure.repository;

import org.example.springcloud13.trip.domain.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    @Query(value = "SELECT COUNT(*) FROM trip_passenger tp WHERE tp.trip_id = ?1 AND tp.passenger_id = ?2", nativeQuery = true)
    Long existRow(Long idTrip, Long idCllient);
}
