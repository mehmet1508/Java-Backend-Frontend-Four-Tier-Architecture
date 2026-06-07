package com.example.backend.model;

import com.example.backend.dtos.VehicleDTO;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name="vehicle")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 32)
    private String brand;
    @Column(length = 32)
    private String model;
    @Column(length = 32)
    private String color;
    @Column(length = 32)
    private String type;
    public VehicleDTO viewAsVehicleDTO() {
        return new VehicleDTO(id, brand, model,color, type);
    }

    public Vehicle(Long id, String brand, String model,String color,String type) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color=color;
        this.type=type;


    }
    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "vehicle-reference")
    private List<Maintenance> maintenances;
}
