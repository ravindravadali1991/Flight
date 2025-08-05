package com.flight.demo.flight.service;

import com.flight.demo.flight.entity.Booking;
import com.flight.demo.flight.entity.Flight;
import com.flight.demo.flight.entity.Plane;

import java.util.List;

public interface FlightService {

    Flight addFlight(Flight flight);

    Plane addPlane(Plane plane);

    Booking addBooking(Booking booking);

    List<Flight> findAllFlight();

    List<Plane> findAllPlane();

     Plane getPlaneByID(int id);

    List<Booking> findAllBooking();

    Booking getBookingByID(int id);

    Flight updateFlight(int id, Flight newflight);

    Plane updatePlane(int id, Plane newplane);

    Booking updateBooking(int id, Booking newBooking);

}
