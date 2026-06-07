package com.example.backend.model;

import com.example.backend.dtos.DriverDTO;
import com.example.backend.dtos.MaintenanceDTO;
import com.example.backend.dtos.VehicleDTO;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name="maintenance")
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime purchaseDate;
    private LocalDateTime deliverDate;

    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    @JsonBackReference(value = "driver-reference")
    private Driver driver;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    @JsonBackReference(value = "vehicle-reference")
    private Vehicle vehicle;
    public Maintenance(Long id, LocalDateTime purchaseDate, LocalDateTime deliverDate) {
        this.id = id;
        this.purchaseDate = purchaseDate;
        this.deliverDate = deliverDate;
    }
    public MaintenanceDTO viewAsMaintenanceDTO() {
        MaintenanceDTO dto = new MaintenanceDTO(this.getId(), this.getPurchaseDate(), this.getDeliverDate());

        if (this.getDriver() != null) {
            dto.setDriverDTO(new DriverDTO(
                    this.getDriver().getId(),
                    this.getDriver().getName(),
                    this.getDriver().getAddress(),
                    this.getDriver().getPhone()
            ));
        }

        if (this.getVehicle() != null) {
            dto.setVehicleDTO(new VehicleDTO(
                    this.getVehicle().getId(),
                    this.getVehicle().getBrand(),
                    this.getVehicle().getModel(),
                    this.getVehicle().getType(),
                    this.getVehicle().getColor()
            ));
        }

        return dto;
    }



}
