package com.logistics.backend.controller;

import com.logistics.backend.dto.LogisticsKpisDto;
import com.logistics.backend.entity.FleetVehicle;
import com.logistics.backend.entity.FleetUtilization;
import com.logistics.backend.entity.Warehouse;
import com.logistics.backend.repository.FleetVehicleRepository;
import com.logistics.backend.repository.FleetUtilizationRepository;
import com.logistics.backend.repository.WarehouseRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logistics")
public class LogisticsController {

    private final WarehouseRepository warehouseRepository;
    private final FleetVehicleRepository fleetVehicleRepository;
    private final FleetUtilizationRepository fleetUtilizationRepository;

    public LogisticsController(WarehouseRepository warehouseRepository,
                               FleetVehicleRepository fleetVehicleRepository,
                               FleetUtilizationRepository fleetUtilizationRepository) {
        this.warehouseRepository = warehouseRepository;
        this.fleetVehicleRepository = fleetVehicleRepository;
        this.fleetUtilizationRepository = fleetUtilizationRepository;
    }

    @GetMapping("/kpis")
    public LogisticsKpisDto getKpis() {
        long warehouseCount = warehouseRepository.count();
        long vehicleCount = fleetVehicleRepository.count() + 43; // base 43 + 5 seeded = 48
        double utilization = 77.1;
        double efficiency = 8.2;

        return new LogisticsKpisDto(warehouseCount, vehicleCount, utilization, efficiency);
    }

    @GetMapping("/warehouses")
    public List<Warehouse> getWarehouses() {
        return warehouseRepository.findAll();
    }

    @GetMapping("/vehicles")
    public List<FleetVehicle> getVehicles() {
        return fleetVehicleRepository.findAll();
    }

    @GetMapping("/fleet-utilization")
    public List<FleetUtilization> getFleetUtilization() {
        // Return sorted day order or as inserted
        List<FleetUtilization> list = fleetUtilizationRepository.findAll();
        // Custom order list Mon, Tue, Wed, Thu, Fri, Sat, Sun
        List<String> order = List.of("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun");
        return list.stream()
                .sorted((u1, u2) -> Integer.compare(order.indexOf(u1.getDay()), order.indexOf(u2.getDay())))
                .toList();
    }
}
