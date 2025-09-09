package com.example.hospitalms.service;

import com.example.hospitalms.exception.DuplicateException;
import com.example.hospitalms.exception.ResourceNotFoundException;
import com.example.hospitalms.mapper.HospitalMapper;
import com.example.hospitalms.model.dto.CreateHospitalRequest;
import com.example.hospitalms.model.dto.HospitalResponse;
import com.example.hospitalms.model.dto.UpdateHospitalRequest;
import com.example.hospitalms.model.entity.Hospital;
import com.example.hospitalms.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class HospitalService {
    private final HospitalRepository hospitalRepository;
    private final HospitalMapper hospitalMapper;

    public HospitalService(HospitalRepository hospitalRepository, HospitalMapper hospitalMapper) {
        this.hospitalRepository = hospitalRepository;
        this.hospitalMapper = hospitalMapper;
    }

    public HospitalResponse createHospital(CreateHospitalRequest request) {
        if(hospitalRepository.existsByLicenseNumber(request.licenseNumber())){
            throw new DuplicateException("License number already exists");
        }
        Hospital hospital = hospitalMapper.toEntity(request);
        hospitalRepository.save(hospital);
        return hospitalMapper.toResponse(hospital);
    }

    public HospitalResponse getHospitalById(UUID id) {

        Hospital hospitalEntity = hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with ID: " + id));

        System.out.println("--- ADDIM 1 (ENTITY): Bazadan gələn obyektin statusu -> isActive = " + hospitalEntity.isActive());

        HospitalResponse responseDto = hospitalMapper.toResponse(hospitalEntity);

        System.out.println("--- ADDIM 2 (DTO): Mapper-dən sonra obyektin statusu -> isActive = " + responseDto.isActive());

        return responseDto;
    }

    public List<HospitalResponse> getAllHospitals() {
        return hospitalRepository.findAll().stream().map(hospitalMapper::toResponse).collect(Collectors.toList());
    }

    public HospitalResponse updateHospital(UUID id, UpdateHospitalRequest request) {
        Hospital existingHospital = findHospitalById(id);
        existingHospital.setName(request.name());
        existingHospital.setLicenseNumber(request.licenseNumber());
        existingHospital.setAddress(request.address());
        existingHospital.setContactInfo(request.contactInfo());

        Hospital updatedHospital = hospitalRepository.save(existingHospital);
        return hospitalMapper.toResponse(updatedHospital);
    }
    public void reactivate(UUID id) {
        Hospital hospital = findHospitalById(id);
        hospital.setActive(true);
        hospitalRepository.save(hospital);
    }

    public void softDelete(UUID id) {
        Hospital hospital = findHospitalById(id);
        hospital.setActive(false);
        hospitalRepository.save(hospital);
    }

    public void hardDelete(UUID id) {
        Hospital hospital = findHospitalById(id);
        hospitalRepository.delete(hospital);
    }

    private Hospital findHospitalById(UUID id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found"));
    }
}
