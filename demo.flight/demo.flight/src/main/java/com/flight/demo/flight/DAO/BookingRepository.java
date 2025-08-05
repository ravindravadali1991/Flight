package com.flight.demo.flight.DAO;
import com.flight.demo.flight.entity.Booking;
import  org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {

    public List<Booking> findAllByPassengerName(String passengername);


}
