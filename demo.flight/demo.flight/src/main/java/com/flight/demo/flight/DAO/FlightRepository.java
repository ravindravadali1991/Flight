package com.flight.demo.flight.DAO;

import com.flight.demo.flight.entity.Flight;
import com.flight.demo.flight.entity.Plane;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer>{
    public List<Flight> findAllByModel(String model);


}
