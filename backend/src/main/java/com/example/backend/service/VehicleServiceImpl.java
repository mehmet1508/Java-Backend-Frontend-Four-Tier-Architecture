package com.example.backend.service;

import com.example.backend.dtos.VehicleDTO;
import com.example.backend.exception.ErrorMessages;
import com.example.backend.exception.ResourceNotFoundException;
import com.example.backend.model.Vehicle;
import com.example.backend.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public VehicleDTO getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_VEHICLE_NOT_FOUND + ": " + id)).viewAsVehicleDTO();
    }

    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(Vehicle::viewAsVehicleDTO).toList();
    }

    public VehicleDTO createVehicle(VehicleDTO vehicleDTO) {

        Vehicle vehicle = new Vehicle(vehicleDTO.getId(), vehicleDTO.getBrand(), vehicleDTO.getModel(),vehicleDTO.getColor(), vehicleDTO.getType());
        return vehicleRepository.save(vehicle).viewAsVehicleDTO();
    }

    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO) {
        Vehicle existingVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));


        existingVehicle.setBrand(vehicleDTO.getBrand());
        existingVehicle.setModel(vehicleDTO.getModel());
        existingVehicle.setColor(vehicleDTO.getColor());
        existingVehicle.setType(vehicleDTO.getType());


        return vehicleRepository.save(existingVehicle).viewAsVehicleDTO();
    }


    public void deleteVehicle(Long id) {
        vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_VEHICLE_NOT_FOUND + ": " + id));
        vehicleRepository.deleteById(id);
    }


}
