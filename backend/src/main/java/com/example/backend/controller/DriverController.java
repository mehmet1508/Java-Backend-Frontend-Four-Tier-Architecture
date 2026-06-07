package com.example.backend.controller;

import com.example.backend.dtos.DriverDTO;
import com.example.backend.model.Driver;
import com.example.backend.repository.DriverRepository;
import com.example.backend.service.DriverServiceImpl;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping(value = "/driver")
public class DriverController {


    private final DriverRepository driverRepository;
    private final DriverServiceImpl driverService;
    public DriverController(DriverServiceImpl driverService,DriverRepository DriverRepository) {
        this.driverService = driverService;
        this.driverRepository = DriverRepository;
    }

    @GetMapping("/all")
    public ResponseEntity<List<DriverDTO>> getAllDrivers(){
        return new ResponseEntity<>(driverService.getAllDriver(), HttpStatus.OK);
    }

    @GetMapping("/pdf")
    public ResponseEntity pdf(Model model) throws FileNotFoundException, JRException {
        List<Driver> drivers = driverRepository.findAll();
        String Path = "C:\\Users\\mehmet kerem çay\\Desktop";
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(drivers);
        File file = ResourceUtils.getFile("classpath:drivers.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport,null, dataSource);
        JasperExportManager.exportReportToPdfFile(jasperPrint,Path+"/report.pdf");

        return new ResponseEntity(HttpStatus.OK);
    }

    @GetMapping(value = "/get/{id}", produces = "application/json")
    public ResponseEntity<DriverDTO> getDriver(@PathVariable Long id) {
        if (id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(driverService.getDriverById(id), HttpStatus.OK);
    }


    @PostMapping(value = "/add", consumes = "application/json", produces = "application/json")
    public ResponseEntity<DriverDTO> addDriver(@RequestBody DriverDTO driverDTO) {
        return new ResponseEntity<>(driverService.createDriver(driverDTO), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DriverDTO> updateDriver(@PathVariable Long id, @RequestBody DriverDTO driverDTO) {
        if (id == null || id == 0 || driverDTO == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(driverService.updateDriver(id, driverDTO), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Driver> deleteDriver(@PathVariable Long id) {
        if (id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        driverService.deleteDriver(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
