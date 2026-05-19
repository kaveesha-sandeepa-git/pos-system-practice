package com.kaveesha.pos.system.Mapper;

import com.kaveesha.pos.system.models.OrderItems;
import com.kaveesha.pos.system.models.Product;
import com.kaveesha.pos.system.payload.dto.OrderItemsDTO;

public class OrderItemsMapper {

    public static OrderItemsDTO toDTO(OrderItems orderItems) {
        if(orderItems == null)return null;
        return OrderItemsDTO.builder()
                .id(orderItems.getId())
                .productId(orderItems.getProduct().getId())
                .quantity(orderItems.getQuantity())
                .price(orderItems.getPrice())
                .product(ProductMapper.toDTO(orderItems.getProduct()))
                .build();


    }
}
