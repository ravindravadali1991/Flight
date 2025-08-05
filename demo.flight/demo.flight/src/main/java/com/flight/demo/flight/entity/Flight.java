package com.flight.demo.flight.entity;



import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.persistence.*;

@NoArgsConstructor
@Entity
@Table(name="flight")
@Data
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id" )
    private int id;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "capacity", nullable = false)
    private int capacity;


}
