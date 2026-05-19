package com.kaveesha.pos.system.repository;

import com.kaveesha.pos.system.models.Order;
import com.kaveesha.pos.system.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);
    List<Order> findByBranchId(Long branchId);
    List<Order> findByCashierUserId(Long cashierUserId);

    List<Order>findByBranchIdAndCreatedAtBetween(Long branchId, LocalDateTime from, LocalDateTime to);

    List<Order> findByCashierAndCreatedAtBetween(User cashier, LocalDateTime from, LocalDateTime to);

    List<Order>findTopfiveByBranchIdOrderByCreatedAtDesc(Long branchId);
}
