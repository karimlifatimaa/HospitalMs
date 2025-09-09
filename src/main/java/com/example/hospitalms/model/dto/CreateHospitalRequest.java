package com.example.hospitalms.model.dto;

import com.example.hospitalms.model.entity.Address;
import com.example.hospitalms.model.entity.ContactInfo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateHospitalRequest(

        @NotBlank(message = "Xəstəxana adı boş ola bilməz.")
        @Size(min = 3, max = 50, message = "Ad 3 ilə 50 simvol arasında olmalıdır.")
        String name,

        @NotBlank(message = "Lisenziya nömrəsi boş ola bilməz.")
        @Size(max = 50, message = "Lisenziya nömrəsi 50 simvoldan çox ola bilməz.")
        String licenseNumber,

        @NotNull(message = "Ünvan məlumatları təqdim edilməlidir.")
        Address address,

        ContactInfo contactInfo
) {}
