package com.example.hospitalms.model.dto;

import com.example.hospitalms.model.entity.Address;
import com.example.hospitalms.model.entity.ContactInfo;

import java.util.UUID;

public record HospitalResponse(
        UUID id,
        String name,
        String licenseNumber,
        Address address,
        ContactInfo contactInfo,
        boolean isActive
) {}