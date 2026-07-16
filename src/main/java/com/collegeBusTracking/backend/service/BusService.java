package com.collegeBusTracking.backend.service;
import com.collegeBusTracking.backend.entity.Bus;
import com.collegeBusTracking.backend.exception.BusNotFoundException;
import com.collegeBusTracking.backend.repository.BusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {
    private final BusRepository busRepository;

    public BusService(BusRepository busRepository)
    {
        this.busRepository=busRepository;
    }
    public List<Bus> getAllBuses()
    {
        return busRepository.findAll();
    }
    public Bus saveBus(Bus bus)
    {
        return busRepository.save(bus);
    }
    public Bus getBusById (Long id)
    {
        Bus bus=busRepository.findById(id).orElse(null);
        if(bus==null)
        {
            throw new BusNotFoundException("Bus Not Found with id: "+id);
        }
        return bus;
    }
    public Bus updateBus (Long id ,Bus updatedBus)
    {
      Bus existingBus=busRepository.findById(id).orElse(null);
      if(existingBus==null)
      {
          throw new BusNotFoundException("Bus not found with id " + id);
      }
      existingBus.setBusNumber(updatedBus.getBusNumber());
      existingBus.setDriverName(updatedBus.getDriverName());
      existingBus.setCapacity(updatedBus.getCapacity());
      return busRepository.save(existingBus);
    }
    public void deleteBus(Long id)
    {
        if(!busRepository.existsById(id))
        {
            throw new BusNotFoundException("Bus not found with id " + id);
        }
        busRepository.deleteById(id);
    }


}
