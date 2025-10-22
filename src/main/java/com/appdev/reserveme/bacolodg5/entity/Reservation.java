package com.appdev.reserveme.bacolodg5.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reservation_id;
    private int user_id;
    private int classroom_id;
    private int schedule_id;
    private String reservation_date;
    private String start_time;
    private String end_time;
    private String purpose;
    private String status;
    private int seats_reserved;

    public Reservation() {
        super();
    }

    public Reservation(int reservation_id, int user_id, int classroom_id, int schedule_id,
                       String reservation_date, String start_time, String end_time,
                       String purpose, String status, int seats_reserved) {
        super();
        this.reservation_id = reservation_id;
        this.user_id = user_id;
        this.classroom_id = classroom_id;
        this.schedule_id = schedule_id;
        this.reservation_date = reservation_date;
        this.start_time = start_time;
        this.end_time = end_time;
        this.purpose = purpose;
        this.status = status;
        this.seats_reserved = seats_reserved;
    }

    public int getReservation_id() {
        return reservation_id;
    }
    public void setReservation_id(int reservation_id) {
        this.reservation_id = reservation_id;
    }

    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getClassroom_id() {
        return classroom_id;
    }
    public void setClassroom_id(int classroom_id) {
        this.classroom_id = classroom_id;
    }

    public int getSchedule_id() {
        return schedule_id;
    }
    public void setSchedule_id(int schedule_id) {
        this.schedule_id = schedule_id;
    }

    public String getReservation_date() {
        return reservation_date;
    }
    public void setReservation_date(String reservation_date) {
        this.reservation_date = reservation_date;
    }

    public String getStart_time() {
        return start_time;
    }
    public void setStart_time(String start_time) {
        this.start_time = start_time;
    }

    public String getEnd_time() {
        return end_time;
    }
    public void setEnd_time(String end_time) {
        this.end_time = end_time;
    }

    public String getPurpose() {
        return purpose;
    }
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public int getSeats_reserved() {
        return seats_reserved;
    }
    public void setSeats_reserved(int seats_reserved) {
        this.seats_reserved = seats_reserved;
    }
}
