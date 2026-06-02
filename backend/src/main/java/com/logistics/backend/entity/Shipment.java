package com.logistics.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    private String id;
    private String trackingNumber;
    private String product;
    private String destination;
    private String status;
    private String eta;
    private int progress;

    private int quantity;
    private String weight;
    private String dimensions;
    private String carrier;
    private String service;
    private String origin;
    private String estimatedDelivery;

    // Sender Info
    private String senderName;
    private String senderPhone;
    private String senderEmail;

    // Recipient Info
    private String recipientName;
    private String recipientPhone;
    private String recipientEmail;
    private String recipientAddress;

    // Creation month helper for aggregation (e.g. "Jan", "Feb")
    private String createdMonth;

    public Shipment() {}

    public Shipment(String id, String trackingNumber, String product, String destination, String status, String eta, int progress, int quantity, String weight, String dimensions, String carrier, String service, String origin, String estimatedDelivery, String senderName, String senderPhone, String senderEmail, String recipientName, String recipientPhone, String recipientEmail, String recipientAddress, String createdMonth) {
        this.id = id;
        this.trackingNumber = trackingNumber;
        this.product = product;
        this.destination = destination;
        this.status = status;
        this.eta = eta;
        this.progress = progress;
        this.quantity = quantity;
        this.weight = weight;
        this.dimensions = dimensions;
        this.carrier = carrier;
        this.service = service;
        this.origin = origin;
        this.estimatedDelivery = estimatedDelivery;
        this.senderName = senderName;
        this.senderPhone = senderPhone;
        this.senderEmail = senderEmail;
        this.recipientName = recipientName;
        this.recipientPhone = recipientPhone;
        this.recipientEmail = recipientEmail;
        this.recipientAddress = recipientAddress;
        this.createdMonth = createdMonth;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getEta() { return eta; }
    public void setEta(String eta) { this.eta = eta; }

    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getWeight() { return weight; }
    public void setWeight(String weight) { this.weight = weight; }

    public String getDimensions() { return dimensions; }
    public void setDimensions(String dimensions) { this.dimensions = dimensions; }

    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getEstimatedDelivery() { return estimatedDelivery; }
    public void setEstimatedDelivery(String estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getSenderPhone() { return senderPhone; }
    public void setSenderPhone(String senderPhone) { this.senderPhone = senderPhone; }

    public String getSenderEmail() { return senderEmail; }
    public void setSenderEmail(String senderEmail) { this.senderEmail = senderEmail; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getRecipientPhone() { return recipientPhone; }
    public void setRecipientPhone(String recipientPhone) { this.recipientPhone = recipientPhone; }

    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }

    public String getRecipientAddress() { return recipientAddress; }
    public void setRecipientAddress(String recipientAddress) { this.recipientAddress = recipientAddress; }

    public String getCreatedMonth() { return createdMonth; }
    public void setCreatedMonth(String createdMonth) { this.createdMonth = createdMonth; }
}
