package com.kaveesha.pos.system.payload.dto;

import com.kaveesha.pos.system.domain.PaymentType;
import com.kaveesha.pos.system.models.Branch;
import com.kaveesha.pos.system.models.Customer;
import com.kaveesha.pos.system.models.OrderItems;
import com.kaveesha.pos.system.models.User;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    private Long id;

    private Double totalAmount;

    private LocalDateTime createdAt;

    private Long branchId;
    private Long customerId;


    private BranchDTO branch;


    private UserDto cashier;


    private Customer customer;

    private List<OrderItemsDTO> items;

    private PaymentType paymentType;

//    private Long  productId;


}
