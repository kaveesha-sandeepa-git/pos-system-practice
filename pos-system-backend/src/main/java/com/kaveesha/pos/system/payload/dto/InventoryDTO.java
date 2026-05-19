package com.kaveesha.pos.system.payload.dto;

import com.kaveesha.pos.system.models.Branch;
import com.kaveesha.pos.system.models.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDTO {

    private Long id;


    private BranchDTO branch;

    private Long branchId;

    private Long productId;

    private ProductDTO product;

    private Integer quantity;

    private LocalDateTime lastUpdated;
}
