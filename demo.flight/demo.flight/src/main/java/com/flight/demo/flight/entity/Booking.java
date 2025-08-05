package com.flight.demo.flight.entity;

import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.persistence.*;

@NoArgsConstructor
@Entity
@Table(name="booking")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id" )
    private int bookingId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;


    @Column(name = "aircraft_id", nullable = false)
    private int aircraftId;
}
