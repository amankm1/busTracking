package com.collegeBusTracking.backend.controller;


import com.collegeBusTracking.backend.entity.Bus;
import com.collegeBusTracking.backend.service.BusService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
public class BusController {
    final BusService busService;
    public BusController(BusService busService)
    {
        this.busService=busService;
    }
  @GetMapping("/buses")
    public ResponseEntity<List<Bus>> getAllBusses()
    {
        List<Bus> buses= busService.getAllBuses();
        return ResponseEntity.ok(buses);
    }
    @PostMapping("/buses")
    public ResponseEntity<Bus> saveBus(@Valid @RequestBody Bus bus) {
       Bus savedBus=busService.saveBus(bus);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBus);
    }
   @GetMapping("/buses/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Long id)
   {
       Bus bus=busService.getBusById(id);
       return ResponseEntity.ok(bus);
   }
   @PutMapping("/buses/{id}")
    public ResponseEntity<Bus> updateBus(@PathVariable Long id,@RequestBody Bus updatedBus)
   {
       Bus bus=busService.updateBus(id,updatedBus);
       return ResponseEntity.ok(bus);
   }@DeleteMapping("/buses/{id}")
    public ResponseEntity<String> deleteBus(@PathVariable Long id)
    {
        busService.deleteBus(id);

        return ResponseEntity.ok("Bus Deleted Successfully");
    }
}
