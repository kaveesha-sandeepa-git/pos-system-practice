package com.kaveesha.pos.system.service;

import com.kaveesha.pos.system.domain.OrderStatus;
import com.kaveesha.pos.system.domain.PaymentType;
import com.kaveesha.pos.system.models.Order;
import com.kaveesha.pos.system.payload.dto.OrderDTO;

import java.util.List;

public interface OrderService {

    OrderDTO createOrder(OrderDTO orderDTO) throws Exception;
    OrderDTO getOrderById(Long orderId) throws Exception;

    List<OrderDTO> getOrdersByBranchId(Long branchId, Long customerId, Long cashierId, PaymentType paymentType, OrderStatus status) throws Exception;

    List<OrderDTO>getOrderByCashier(Long cashierUserId);
    void deleteOrder(Long orderId) throws Exception;
    List<OrderDTO>getTodayOrdersByBranch(Long branchId) throws Exception;
    List<OrderDTO>getOrderByCustomerId(Long customerId) throws Exception;
    List<OrderDTO>getTopFiveRecentOrdersByBranchId(Long branchId)throws Exception ;



}
