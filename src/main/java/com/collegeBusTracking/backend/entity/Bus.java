package com.collegeBusTracking.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="bus")
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String busNumber;
    private String driverName;
    private Integer capacity;
}
