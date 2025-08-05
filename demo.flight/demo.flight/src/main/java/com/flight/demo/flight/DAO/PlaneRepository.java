package com.flight.demo.flight.DAO;
import com.flight.demo.flight.entity.Flight;
import com.flight.demo.flight.entity.Plane;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PlaneRepository extends JpaRepository<Plane, Integer>{
    public List<Plane> findAllByOrigin(String origin);
}
