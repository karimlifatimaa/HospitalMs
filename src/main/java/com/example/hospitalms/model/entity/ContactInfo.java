package com.example.hospitalms.model.entity;

import java.util.List;

public record ContactInfo(
        String primaryPhoneNumber,
        List<String> additionalPhoneNumbers,
        String email,
        String website
) {}
