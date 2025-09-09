package com.example.hospitalms.controller;

import com.example.hospitalms.model.dto.CreateHospitalRequest;
import com.example.hospitalms.model.dto.HospitalResponse;
import com.example.hospitalms.model.dto.UpdateHospitalRequest;
import com.example.hospitalms.service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {
    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @PostMapping
    public ResponseEntity<HospitalResponse> createHospital(@RequestBody @Valid CreateHospitalRequest request){

        return new ResponseEntity<>(hospitalService.createHospital(request), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<HospitalResponse> getHospitalById(@PathVariable UUID id) {
        return ResponseEntity.ok(hospitalService.getHospitalById(id));
    }

    @GetMapping
    public ResponseEntity<List<HospitalResponse>> getAllHospitals (){
        return ResponseEntity.ok(hospitalService.getAllHospitals());
    }
    @PutMapping("/{id}")
    public ResponseEntity<HospitalResponse> updateHospital(@PathVariable UUID id, @Valid @RequestBody UpdateHospitalRequest request) {
        return ResponseEntity.ok(hospitalService.updateHospital(id, request));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> reactivateHospital(@PathVariable UUID id) {
        hospitalService.reactivate(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDeleteHospital(@PathVariable UUID id) {
        hospitalService.softDelete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/force")
    public ResponseEntity<Void> hardDeleteHospital(@PathVariable UUID id) {
        hospitalService.hardDelete(id);
        return ResponseEntity.noContent().build();
    }
}
