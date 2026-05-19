package com.kaveesha.pos.system.repository;

import com.kaveesha.pos.system.models.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItems,Long> {

}
