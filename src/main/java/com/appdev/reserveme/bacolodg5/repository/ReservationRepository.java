package com.appdev.reserveme.bacolodg5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.appdev.reserveme.bacolodg5.entity.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    // You can add custom queries here, for example:
    // List<Reservation> findByStatus(String status);
}
