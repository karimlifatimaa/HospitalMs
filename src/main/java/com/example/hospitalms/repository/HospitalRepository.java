package com.example.hospitalms.repository;

import com.example.hospitalms.model.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HospitalRepository extends JpaRepository<Hospital, UUID> {
    boolean existsByLicenseNumber(String licenseNumber);
}
