package org.jai.kanabar.tech.home.mapper;

import org.jai.kanabar.tech.home.model.dto.CreateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UserAddress;
import org.jai.kanabar.tech.home.model.dto.UserResponse;
import org.jai.kanabar.tech.home.model.entity.AddressEntity;
import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Entity -> DTO
    public UserResponse toResponse(UserEntity entity) {
        if (entity == null) return null;

        return UserResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .createdTimestamp(entity.getCreatedTimestamp())
                .updatedTimestamp(entity.getUpdatedTimestamp())
                .address(toDtoAddress(entity.getAddress()))
                .build();
    }

    // Helper for Address mapping
    private UserAddress toDtoAddress(AddressEntity address) {
        if (address == null) return null;
        return UserAddress.builder()
                .line1(address.getLine1())
                .line2(address.getLine2())
                .line3(address.getLine3())
                .town(address.getTown())
                .county(address.getCounty())
                .postcode(address.getPostcode())
                .build();
    }

    // DTO -> Entity (Used in Create)
    public UserEntity toEntity(CreateUserRequest request, String generatedId) {
        return UserEntity.builder()
                .id(generatedId)
                .name(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(AddressEntity.builder()
                        .line1(request.getAddress().getLine1())
                        .line2(request.getAddress().getLine2())
                        .line3(request.getAddress().getLine3())
                        .town(request.getAddress().getTown())
                        .county(request.getAddress().getCounty())
                        .postcode(request.getAddress().getPostcode())
                        .build())
                .build();
    }
}