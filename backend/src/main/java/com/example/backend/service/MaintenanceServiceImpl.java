package com.example.backend.service;

import com.example.backend.dtos.DriverDTO;
import com.example.backend.dtos.MaintenanceDTO;
import com.example.backend.dtos.VehicleDTO;
import com.example.backend.exception.ErrorMessages;
import com.example.backend.exception.ResourceNotFoundException;
import com.example.backend.model.Driver;
import com.example.backend.model.Maintenance;
import com.example.backend.model.Vehicle;
import com.example.backend.repository.DriverRepository;
import com.example.backend.repository.MaintenanceRepository;
import com.example.backend.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MaintenanceServiceImpl implements MaintenanceService {
    private final MaintenanceRepository MaintenanceRepository;
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;


    public MaintenanceServiceImpl(MaintenanceRepository MaintenanceRepository, VehicleRepository vehicleRepository, DriverRepository driverRepository) {
        this.MaintenanceRepository = MaintenanceRepository;
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    public MaintenanceDTO getMaintenanceById(Long id) {
        Maintenance r = MaintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MAINTENANCE_NOT_FOUND + ": " + id));
        MaintenanceDTO maintenanceDTO = new MaintenanceDTO(r.getId(), r.getPurchaseDate(), r.getDeliverDate());
        DriverDTO DriverDTO = new DriverDTO(r.getDriver().getId(), r.getDriver().getName(), r.getDriver().getAddress(),r.getDriver().getPhone());
        maintenanceDTO.setDriverDTO(DriverDTO);
        VehicleDTO vehicleDTO = new VehicleDTO(r.getVehicle().getId(), r.getVehicle().getColor(), r.getVehicle().getModel(), r.getVehicle().getType(),r.getVehicle().getColor());
        maintenanceDTO.setVehicleDTO(vehicleDTO);
        return maintenanceDTO;
    }

    public List<MaintenanceDTO> getAllMaintenance() {
        return MaintenanceRepository.findAll().stream().map(Maintenance::viewAsMaintenanceDTO).toList();
    }

    public MaintenanceDTO createMaintenance(MaintenanceDTO maintenanceDTO) {
        Maintenance maintenance = new Maintenance();
        maintenance.setPurchaseDate(maintenanceDTO.getPurchaseDate());
        maintenance.setDeliverDate(maintenanceDTO.getDeliverDate());


        Vehicle vehicle = vehicleRepository.findById(maintenanceDTO.getVehicleDTO().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + maintenanceDTO.getVehicleDTO().getId()));

        Driver driver = driverRepository.findById(maintenanceDTO.getDriverDTO().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + maintenanceDTO.getDriverDTO().getId()));


        maintenance.setVehicle(vehicle);
        maintenance.setDriver(driver);


        return MaintenanceRepository.save(maintenance).viewAsMaintenanceDTO();
    }


    public MaintenanceDTO updateMaintenance(Long id, MaintenanceDTO maintenanceDTO) {
        Maintenance existing = MaintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MAINTENANCE_NOT_FOUND + ": " + id));

        existing.setPurchaseDate(maintenanceDTO.getPurchaseDate());
        existing.setDeliverDate(maintenanceDTO.getDeliverDate());

        if (maintenanceDTO.getVehicleDTO() != null) {
            Vehicle vehicle = vehicleRepository.findById(maintenanceDTO.getVehicleDTO().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + maintenanceDTO.getVehicleDTO().getId()));
            existing.setVehicle(vehicle);
        }

        if (maintenanceDTO.getDriverDTO() != null) {
            Driver driver = driverRepository.findById(maintenanceDTO.getDriverDTO().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + maintenanceDTO.getDriverDTO().getId()));
            existing.setDriver(driver);
        }

        return MaintenanceRepository.save(existing).viewAsMaintenanceDTO();
    }

    public void deleteMaintenance(Long id) {
        MaintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MAINTENANCE_NOT_FOUND + ": " + id));
        MaintenanceRepository.deleteById(id);
    }
}
