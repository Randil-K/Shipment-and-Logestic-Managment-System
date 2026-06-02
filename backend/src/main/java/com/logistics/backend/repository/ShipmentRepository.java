package com.logistics.backend.repository;

import com.logistics.backend.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, String> {
    List<Shipment> findTop5ByOrderByIdDesc();
    long countByStatus(String status);
}
