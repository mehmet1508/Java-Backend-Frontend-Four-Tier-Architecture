package com.example.backend.service;

import com.example.backend.dtos.VehicleDTO;
import com.example.backend.model.Vehicle;

import java.util.List;

public interface VehicleService {
    public List<VehicleDTO> getAllVehicles();
    public VehicleDTO getVehicleById(Long id);
    public VehicleDTO createVehicle(VehicleDTO vehicleDTO);
    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO);
    public void deleteVehicle(Long id);

}

