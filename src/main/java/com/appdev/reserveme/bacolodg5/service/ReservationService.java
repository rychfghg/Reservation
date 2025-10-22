package com.appdev.reserveme.bacolodg5.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.reserveme.bacolodg5.entity.Reservation;
import com.appdev.reserveme.bacolodg5.repository.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    ReservationRepository rrepo;

    public ReservationService() {
        super();
    }

    // Create of CRUD
    public Reservation createReservation(Reservation reservation) {
        return rrepo.save(reservation);
    }

    // Read of CRUD
    public List<Reservation> getAllReservations() {
        return rrepo.findAll();
    }

    public Optional<Reservation> getReservationById(int id) {
        return rrepo.findById(id);
    }

    // Update of CRUD
    public Reservation updateReservation(int id, Reservation newReservation) {
        return rrepo.findById(id).map(res -> {
            res.setUser_id(newReservation.getUser_id());
            res.setClassroom_id(newReservation.getClassroom_id());
            res.setSchedule_id(newReservation.getSchedule_id());
            res.setReservation_date(newReservation.getReservation_date());
            res.setStart_time(newReservation.getStart_time());
            res.setEnd_time(newReservation.getEnd_time());
            res.setPurpose(newReservation.getPurpose());
            res.setStatus(newReservation.getStatus());
            res.setSeats_reserved(newReservation.getSeats_reserved());
            return rrepo.save(res);
        }).orElseGet(() -> {
            newReservation.setReservation_id(id);
            return rrepo.save(newReservation);
        });
    }

    // Delete of CRUD
    public String deleteReservation(int id) {
        if (rrepo.existsById(id)) {
            rrepo.deleteById(id);
            return "Reservation with ID " + id + " has been deleted successfully.";
        } else {
            return "Reservation with ID " + id + " not found.";
        }
    }
}
