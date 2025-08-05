package com.flight.demo.flight.entity;
import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.persistence.*;

@NoArgsConstructor
@Entity
@Table(name="plane")
@Data
public class Plane {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aircraft_id" )
    private int aircraftId;

    @Column(name = "plane_number", nullable = false)
    private String planeNumber;

    @Column(name = "origin", nullable = false)
    private String origin;

    @Column(name = "destination", nullable = false)
    private String destination;
}
