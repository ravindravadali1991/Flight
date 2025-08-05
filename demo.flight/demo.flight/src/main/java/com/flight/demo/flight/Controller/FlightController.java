package com.flight.demo.flight.Controller;

import com.flight.demo.flight.entity.Booking;
import com.flight.demo.flight.entity.Flight;
import com.flight.demo.flight.entity.Plane;
import com.flight.demo.flight.service.FlightService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FlightController {

    @Autowired
    public FlightService flightService;
    @PostMapping("/v1/flight")
    public Flight addFlight(@RequestBody Flight flight){

        return flightService.addFlight(flight);


    }

    @PostMapping("/v1/planes")
    public Plane addPlane(@RequestBody Plane plane){

        return flightService.addPlane(plane);


    }
    @PostMapping("/v1/booking")
    public Booking addBooking(@RequestBody Booking booking){

        return flightService.addBooking(booking);


    }
    @GetMapping("/flight")
    public List<Flight> findAllFlight(){

        return flightService.findAllFlight();
    }

    @GetMapping("/v1/plane")
    public List<Plane> findAllPlane(){

        return flightService.findAllPlane();
    }

    @GetMapping("/v1/plane/{id}")
    public Plane findPlaneByID(@PathVariable int id){

         Plane planeID =flightService.getPlaneByID(id);
        return planeID;
    }

    @GetMapping("/v1/booking")
    public List<Booking> findAllBookings(){

        return flightService.findAllBooking();
    }

    @GetMapping("/v1/booking/{id}")
    public Booking findBookingByID(@PathVariable int id){

        Booking bookingID =flightService.getBookingByID(id);
        return bookingID;
    }

    @PutMapping("/flight/{id}")
    public ResponseEntity<Flight>  ChangeFlight(@PathVariable int id ,@RequestBody @Valid Flight newflight){

        if (id <= 0) {
            Flight errorFlight = new Flight();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorFlight);
        }

        return ResponseEntity.ok(flightService.updateFlight(id,newflight));
}

    @PutMapping("/plane/{id}")
    public ResponseEntity<Plane>  ChangePlane(@PathVariable int id ,@RequestBody @Valid Plane newplane){

        if (id <= 0) {
            Plane errorPlane = new Plane();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorPlane);
        }

        return ResponseEntity.ok(flightService.updatePlane(id,newplane));
    }

    @PutMapping("/booking/{id}")
    public ResponseEntity<Booking>  ChangeBooking(@PathVariable int id ,@RequestBody @Valid Booking newbooking){

        if (id <= 0) {
            Booking errorBooking = new Booking();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBooking);
        }

        return ResponseEntity.ok(flightService.updateBooking(id,newbooking));
    }



}
