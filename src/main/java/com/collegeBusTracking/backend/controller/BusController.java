package com.collegeBusTracking.backend.controller;


import com.collegeBusTracking.backend.entity.Bus;
import com.collegeBusTracking.backend.repository.BusRepository;
import com.collegeBusTracking.backend.service.BusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BusController {
    final BusService busService;
    public BusController(BusService busService)
    {
        this.busService=busService;
    }
  @GetMapping("/buses")
    public List<Bus> getAllBusses()
    {
        return busService.getAllBuses();
    }
    @PostMapping("/buses")
    public Bus saveBus(@RequestBody Bus bus) {
        return busService.saveBus(bus);
    }
   @GetMapping("/buses/{id}")
    public Bus getBusById(@PathVariable Long id)
   {
       return busService.getBusById(id);
   }
   @PutMapping("/buses/{id}")
    public Bus updateBus(@PathVariable Long id,@RequestBody Bus updatedBus)
   {
       return busService.updateBus(id,updatedBus);
   }@DeleteMapping("/buses/{id}")
      public String deleteBus(@PathVariable Long id)
    {
        return busService.deleteBus(id);
    }
}
