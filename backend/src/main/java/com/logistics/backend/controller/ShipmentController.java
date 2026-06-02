package com.logistics.backend.controller;

import com.logistics.backend.dto.TrackingDetailsDto;
import com.logistics.backend.entity.Shipment;
import com.logistics.backend.entity.TrackingEvent;
import com.logistics.backend.repository.ShipmentRepository;
import com.logistics.backend.repository.TrackingEventRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentRepository shipmentRepository;
    private final TrackingEventRepository trackingEventRepository;
    private final Random random = new Random();

    public ShipmentController(ShipmentRepository shipmentRepository, TrackingEventRepository trackingEventRepository) {
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
    }

    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable String id) {
        return shipmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/tracking")
    public ResponseEntity<TrackingDetailsDto> getTrackingDetails(@PathVariable String id) {
        return shipmentRepository.findById(id)
                .map(shipment -> {
                    List<TrackingEvent> events = trackingEventRepository.findByShipmentIdOrderByTimestampDesc(id);
                    
                    TrackingDetailsDto.SenderDto sender = new TrackingDetailsDto.SenderDto(
                            shipment.getSenderName() != null ? shipment.getSenderName() : "TechParts Warehouse",
                            shipment.getSenderPhone() != null ? shipment.getSenderPhone() : "+1 (415) 555-0123",
                            shipment.getSenderEmail() != null ? shipment.getSenderEmail() : "shipping@techparts.com"
                    );

                    TrackingDetailsDto.RecipientDto recipient = new TrackingDetailsDto.RecipientDto(
                            shipment.getRecipientName() != null ? shipment.getRecipientName() : "Elite Electronics Store",
                            shipment.getRecipientPhone() != null ? shipment.getRecipientPhone() : "+1 (212) 555-0198",
                            shipment.getRecipientEmail() != null ? shipment.getRecipientEmail() : "receiving@eliteelectronics.com",
                            shipment.getRecipientAddress() != null ? shipment.getRecipientAddress() : shipment.getDestination()
                    );

                    TrackingDetailsDto dto = new TrackingDetailsDto(
                            shipment.getId(),
                            shipment.getTrackingNumber(),
                            shipment.getProduct(),
                            shipment.getQuantity(),
                            shipment.getWeight() != null ? shipment.getWeight() : "10.0 kg",
                            shipment.getDimensions() != null ? shipment.getDimensions() : "50x50x50 cm",
                            shipment.getCarrier() != null ? shipment.getCarrier() : "FastTrack Logistics",
                            shipment.getService() != null ? shipment.getService() : "Express Delivery",
                            shipment.getOrigin() != null ? shipment.getOrigin() : "San Francisco, CA",
                            shipment.getDestination(),
                            shipment.getEstimatedDelivery() != null ? shipment.getEstimatedDelivery() : "2 days",
                            shipment.getStatus(),
                            shipment.getProgress(),
                            sender,
                            recipient,
                            events
                    );
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {
        // Generate random ID & tracking number
        String shipmentId = "SH-2026-" + (1000 + random.nextInt(9000));
        String trackingNum = "TRK" + (100000 + random.nextInt(900000)) + "JK" + (100 + random.nextInt(900));

        shipment.setId(shipmentId);
        shipment.setTrackingNumber(trackingNum);
        shipment.setCreatedMonth("May");
        
        if (shipment.getStatus() == null) {
            shipment.setStatus("In Transit");
        }
        if (shipment.getProgress() == 0) {
            shipment.setProgress(15);
        }
        if (shipment.getEta() == null) {
            shipment.setEta("3 days");
        }
        if (shipment.getWeight() == null || shipment.getWeight().isEmpty()) {
            shipment.setWeight("12.5 kg");
        }
        if (shipment.getDimensions() == null || shipment.getDimensions().isEmpty()) {
            shipment.setDimensions("60 x 40 x 30 cm");
        }
        if (shipment.getCarrier() == null || shipment.getCarrier().isEmpty()) {
            shipment.setCarrier("FastTrack Logistics");
        }
        if (shipment.getService() == null || shipment.getService().isEmpty()) {
            shipment.setService("Express Delivery");
        }
        if (shipment.getOrigin() == null || shipment.getOrigin().isEmpty()) {
            shipment.setOrigin("San Francisco, CA 94102");
        }
        if (shipment.getSenderName() == null || shipment.getSenderName().isEmpty()) {
            shipment.setSenderName("TechParts Warehouse");
            shipment.setSenderPhone("+1 (415) 555-0123");
            shipment.setSenderEmail("shipping@techparts.com");
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime now = LocalDateTime.now();

        if (shipment.getEstimatedDelivery() == null || shipment.getEstimatedDelivery().isEmpty()) {
            shipment.setEstimatedDelivery(dtf.format(now.plusDays(3)));
        }

        Shipment savedShipment = shipmentRepository.save(shipment);

        // Add initial tracking events
        trackingEventRepository.saveAll(List.of(
            new TrackingEvent(shipmentId, "Processing", shipment.getOrigin(), dtf.format(now), "Package registered and processed at origin facility", true, "Package"),
            new TrackingEvent(shipmentId, "Picked Up", shipment.getOrigin(), dtf.format(now.minusHours(2)), "Package picked up from warehouse", true, "CheckCircle")
        ));

        return savedShipment;
    }

    @PostMapping("/{id}/action/download-label")
    public ResponseEntity<String> downloadLabel(@PathVariable String id) {
        return ResponseEntity.ok("Label download triggered successfully for shipment: " + id);
    }

    @PostMapping("/{id}/action/report-issue")
    public ResponseEntity<Shipment> reportIssue(@PathVariable String id) {
        return shipmentRepository.findById(id)
                .map(shipment -> {
                    shipment.setStatus("Delayed");
                    shipment.setProgress(Math.max(20, shipment.getProgress() - 10)); // drop progress slightly due to delay
                    shipment.setEta("Delayed - Check Updates");
                    Shipment updated = shipmentRepository.save(shipment);

                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    trackingEventRepository.save(new TrackingEvent(
                            id, "Delayed", "En-Route Facility", dtf.format(LocalDateTime.now()),
                            "Shipment delayed - Alert raised by operations team", true, "AlertTriangle"
                    ));

                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
