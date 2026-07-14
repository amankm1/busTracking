package com.collegeBusTracking.backend.controller;


import com.collegeBusTracking.backend.entity.Bus;
import com.collegeBusTracking.backend.repository.BusRepository;
import com.collegeBusTracking.backend.service.BusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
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

}
