package com.appdev.reserveme.bacolodg5.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.appdev.reserveme.bacolodg5.entity.Reservation;
import com.appdev.reserveme.bacolodg5.service.ReservationService;

@RestController
@RequestMapping(method = RequestMethod.GET, path = "/api/reservation")
public class ReservationController {

    @Autowired
    ReservationService rserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, this is Reservation Controller";
    }

    // Create
    @PostMapping("/add")
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return rserv.createReservation(reservation);
    }

    // Read all
    @GetMapping("/getAll")
    public List<Reservation> getAllReservations() {
        return rserv.getAllReservations();
    }

    // Read by ID
    @GetMapping("/get/{id}")
    public Optional<Reservation> getReservationById(@PathVariable int id) {
        return rserv.getReservationById(id);
    }

    // Update
    @PutMapping("/update/{id}")
    public Reservation updateReservation(@PathVariable int id, @RequestBody Reservation reservation) {
        return rserv.updateReservation(id, reservation);
    }

    // Delete
    @DeleteMapping("/delete/{id}")
    public String deleteReservation(@PathVariable int id) {
        return rserv.deleteReservation(id);
    }
}
