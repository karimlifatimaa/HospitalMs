package com.example.hospitalms.model.entity;

public record Address(
        String city,
        String district,
        String street,
        String building,
        String postalCode
) {}