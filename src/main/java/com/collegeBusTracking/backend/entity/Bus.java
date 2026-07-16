package com.collegeBusTracking.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name="bus")
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Bus number is required")
    private String busNumber;
    @NotBlank(message ="Driver Name is Required")
    private String driverName;
    @Min(value=1,message = "Capacity must be at least 1")
    private Integer capacity;
}
