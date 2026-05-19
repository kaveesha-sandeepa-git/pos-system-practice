package com.kaveesha.pos.system.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItems {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


    private Integer quantity;

    private Double price;

    @ManyToOne
//    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    private Order order;



}