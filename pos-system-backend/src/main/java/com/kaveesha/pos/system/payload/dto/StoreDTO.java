package com.kaveesha.pos.system.payload.dto;

import com.kaveesha.pos.system.domain.StoreStatus;
import com.kaveesha.pos.system.models.StoreContact;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class StoreDTO {


    private Long id;

    private String brand;

    private UserDto storeAdmin;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String description;

    private String storeType;

    private StoreStatus status;

    private StoreContact contact;

}
