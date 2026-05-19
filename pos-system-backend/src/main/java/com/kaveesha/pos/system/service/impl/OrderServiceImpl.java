package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Mapper.OrderMapper;
import com.kaveesha.pos.system.domain.OrderStatus;
import com.kaveesha.pos.system.domain.PaymentType;
import com.kaveesha.pos.system.models.*;
import com.kaveesha.pos.system.payload.dto.OrderDTO;
import com.kaveesha.pos.system.payload.dto.OrderItemsDTO;
import com.kaveesha.pos.system.repository.OrderRepository;
import com.kaveesha.pos.system.repository.ProductRepository;
import com.kaveesha.pos.system.service.OrderService;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final ProductRepository productRepository;

    @Override
    public OrderDTO createOrder(OrderDTO orderDTO) throws Exception {
        User cashier = userService.getCurrentUser();

        Branch branch = cashier.getBranch();
        if(branch == null ){
            throw new Exception("cashier branch is null");
        }

        Order order =  Order.builder()
                .branch(branch)
                .cashier(cashier)
                .customer(orderDTO.getCustomer())
                .paymentType(orderDTO.getPaymentType())
                .build();

        List<OrderItems> orderItems = orderDTO.getItems().stream().map(
                itemDto ->{
                    Product product = null;
                    try {
                        product = productRepository.findById(itemDto.getProductId()).orElseThrow(() -> new Exception("product not found"));
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    return OrderItems.builder()
                            .product(product)
                            .quantity(itemDto.getQuantity())
                            .price(product.getSellingPrice()*itemDto.getQuantity())
                            .order(order)
                            .build();

                }
        ).toList();

        double total  = orderItems.stream().mapToDouble(OrderItems::getPrice).sum();

        order.setTotalAmount(total);

        order.setItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toDTO(savedOrder);
    }

    @Override
    public OrderDTO getOrderById(Long orderId) throws Exception {
        return orderRepository.findById(orderId)
                .map(OrderMapper::toDTO).orElseThrow(
                () -> new Exception("order not found with id " + orderId)
        );
    }

    @Override
    public List<OrderDTO> getOrdersByBranchId(Long branchId, Long customerId, Long cashierId, PaymentType paymentType, OrderStatus status) throws Exception {
        return orderRepository.findByBranchId(branchId).stream().filter(
                order -> customerId==null || (order.getCustomer()!=null && order.getCustomer().getId().equals(customerId))
        ).filter(order -> cashierId==null || (order.getCashier()!=null && order.getCashier().getUserId().equals(cashierId)))
                .filter(order -> paymentType==null || order.getPaymentType()==paymentType)
                .map(OrderMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<OrderDTO> getOrderByCashier(Long cashierUserId) {
        return orderRepository.findByCashierUserId(cashierUserId).stream().map(OrderMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(Long orderId) throws Exception {

        Order order = orderRepository.findById(orderId).orElseThrow(() -> new Exception("order not found with id " + orderId));

        orderRepository.delete(order);

    }

    @Override
    public List<OrderDTO> getTodayOrdersByBranch(Long branchId) throws Exception {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today .atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay();


        return orderRepository.findByBranchIdAndCreatedAtBetween(branchId,start,end).stream().map(OrderMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<OrderDTO> getOrderByCustomerId(Long customerId) throws Exception {
        return orderRepository.findByCustomerId(customerId).stream().map(OrderMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<OrderDTO> getTopFiveRecentOrdersByBranchId(Long branchId) throws Exception {
        return orderRepository.findTopfiveByBranchIdOrderByCreatedAtDesc(branchId).stream().map(OrderMapper::toDTO).collect(Collectors.toList());
    }
}
