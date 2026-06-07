package com.example.backend.dtos;

import java.time.LocalDateTime;

public class MaintenanceDTO {
    private Long id;
    private LocalDateTime purchaseDate;
    private LocalDateTime deliverDate;
    private DriverDTO DriverDTO;
    private VehicleDTO vehicleDTO;


    public MaintenanceDTO(Long id, LocalDateTime purchaseDate, LocalDateTime deliverDate) {
        this.id = id;
        this.purchaseDate = purchaseDate;
        this.deliverDate = deliverDate;
    }




    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }
    public void setPurchaseDate(LocalDateTime purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
    public LocalDateTime getDeliverDate() {
        return deliverDate;
    }
    public void setDeliverDate(LocalDateTime deliverDate) {
        this.deliverDate = deliverDate;
    }
    public DriverDTO getDriverDTO() {
        return DriverDTO;
    }

    public void setDriverDTO(DriverDTO DriverDTO) {
        this.DriverDTO = DriverDTO;
    }

    public VehicleDTO getVehicleDTO() {
        return vehicleDTO;
    }

    public void setVehicleDTO(VehicleDTO vehicleDTO) {
        this.vehicleDTO = vehicleDTO;
    }

}
