package com.example.hospitalms.mapper;

import com.example.hospitalms.model.dto.CreateHospitalRequest;
import com.example.hospitalms.model.dto.HospitalResponse;
import com.example.hospitalms.model.entity.Hospital;

import org.springframework.stereotype.Component;

//@Mapper(componentModel = "spring")
//public interface HospitalMapper {
//    HospitalResponse toResponse(Hospital hospital);
//
//    /**
//     * CreateHospitalRequest DTO-sunu yeni bir Hospital Entity-sinə çevirir.
//     * DTO-da olmayan sahələr (id, isActive və s.) nəzərə alınmayacaq.
//     */
////    @Mapping(target = "id", ignore = true) // id-ni kopyalamağa çalışma
////    @Mapping(target = "isActive", ignore = true) // isActive-i kopyalamağa çalışma
////    @Mapping(target = "createdAt", ignore = true)
////    @Mapping(target = "updatedAt", ignore = true)
//    Hospital toEntity(CreateHospitalRequest request);
//}
@Component
public class HospitalMapper {

    public HospitalResponse toResponse(Hospital entity) {
        if (entity == null) {
            return null;
        }
        return new HospitalResponse(
                entity.getId(),
                entity.getName(),
                entity.getLicenseNumber(),
                entity.getAddress(),
                entity.getContactInfo(),
                entity.isActive()
        );
    }

    public Hospital toEntity(CreateHospitalRequest request) {
        if (request == null) {
            return null;
        }
        Hospital entity = new Hospital();
        entity.setName(request.name());
        entity.setLicenseNumber(request.licenseNumber());
        entity.setAddress(request.address());
        entity.setContactInfo(request.contactInfo());
        // isActive üçün olan default dəyər entity-nin özündə təyin olunduğu üçün
        // burada ona toxunmuruq.
        return entity;
    }
}