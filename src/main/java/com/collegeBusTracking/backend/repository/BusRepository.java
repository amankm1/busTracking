package com.collegeBusTracking.backend.repository;
import com.collegeBusTracking.backend.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BusRepository extends JpaRepository<Bus,Long> {
}
