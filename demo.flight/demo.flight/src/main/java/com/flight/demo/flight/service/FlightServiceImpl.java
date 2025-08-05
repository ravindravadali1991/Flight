package com.flight.demo.flight.service;

import com.flight.demo.flight.DAO.BookingRepository;
import com.flight.demo.flight.DAO.FlightRepository;
import com.flight.demo.flight.DAO.PlaneRepository;
import com.flight.demo.flight.entity.Booking;
import com.flight.demo.flight.entity.Flight;
import com.flight.demo.flight.entity.Plane;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    public FlightRepository flightRepository;

    @Autowired
    public PlaneRepository planeRepository;

    @Autowired
    public BookingRepository bookingRepository;


    @Override
    public Flight addFlight(Flight flight){
    return flightRepository.save(flight);
    }

    @Override
    public Plane addPlane(Plane plane){

        return planeRepository.save(plane);
    }
    @Override
    public Booking addBooking(Booking booking){

        return bookingRepository.save(booking);
    }
    public List<Flight> findAllFlight(){

        return flightRepository.findAll();
    }

    public List<Plane> findAllPlane(){

        return planeRepository.findAll();
    }
    public Plane getPlaneByID(int id){

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer");
        }
        return planeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Income record with id " + id + " not found"));

    }
    public List<Booking> findAllBooking(){

        return bookingRepository.findAll();
    }
    public Booking getBookingByID(int id){
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer");
        }
        return bookingRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Income record with id " + id + " not found"));

    }
    public Flight updateFlight(int id, Flight newflight){

        Flight existingFlight = flightRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Income record with id " + id + " not found"));;

        existingFlight.setCapacity(newflight.getCapacity());
        existingFlight.setModel(newflight.getModel());

        return flightRepository.save(existingFlight);

    }

    public Plane updatePlane(int id, Plane newplane){

        Plane existingPlane = planeRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Income record with id " + id + " not found"));;

        existingPlane.setPlaneNumber(newplane.getPlaneNumber());

        existingPlane.setOrigin(newplane.getOrigin());

        existingPlane.setDestination(newplane.getDestination());



        return planeRepository.save(existingPlane);

    }

    public Booking updateBooking(int id, Booking newBooking){

        Booking existingBooking = bookingRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Income record with id " + id + " not found"));;

        existingBooking.setSeatNumber(newBooking.getSeatNumber());

        existingBooking.setPassengerName(newBooking.getPassengerName());


        return bookingRepository.save(existingBooking);

    }


}
