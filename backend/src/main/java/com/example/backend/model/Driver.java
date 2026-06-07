package com.example.backend.model;

import com.example.backend.dtos.DriverDTO;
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
@Table(name="driver")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50)
    private String name;
    @Column(length = 100)
    private String address;
    @Column(length = 50)
    private String phone;
    public DriverDTO viewAsDriverDTO() {
        return new DriverDTO(id, name, address,phone);
    }
    public Driver(Long id, String name, String address,String phone) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone=phone;
    }
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "driver-reference")
    private List<Maintenance> maintenances;
}
