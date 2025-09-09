package com.example.hospitalms.model.dto;

import java.util.UUID;

public record HospitalSummaryResponse(
        UUID id,
        String name,
        String licenseNumber
) {}