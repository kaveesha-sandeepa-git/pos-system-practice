package com.kaveesha.pos.system.Controller;

import com.kaveesha.pos.system.domain.OrderStatus;
import com.kaveesha.pos.system.domain.PaymentType;
import com.kaveesha.pos.system.payload.dto.OrderDTO;
import com.kaveesha.pos.system.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.hibernate.type.OrderedMapType;
import org.hibernate.validator.constraints.ParameterScriptAssert;
import org.springframework.core.Ordered;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.metadata.HsqlTableMetaDataProvider;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Stack;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO orderDTO) throws Exception {

        OrderDTO newOrder = orderService.createOrder(orderDTO);
        return ResponseEntity.ok(newOrder);

    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderBuId(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<OrderDTO>> getOrderByBranch(@PathVariable Long branchId, @RequestParam(required = false) Long customerId
            , @RequestParam(required = false) Long cashierId
            , @RequestParam(required = false)PaymentType paymentType
            , @RequestParam(required = false) OrderStatus status


    ) throws Exception {
        return ResponseEntity.ok(orderService.getOrdersByBranchId(branchId,customerId,cashierId,paymentType, status));
    }

    @GetMapping("/cashier/{id}")
    public ResponseEntity<List<OrderDTO>> getOrderByCashierId(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(orderService.getOrderByCashier(id));
    }

    @GetMapping("/today/branch/{id}")
    public ResponseEntity<List<OrderDTO>> getTodayOrder(
            @PathVariable Long id
    ) throws Exception {
        return ResponseEntity.ok(orderService.getTodayOrdersByBranch(id));
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<OrderDTO>> getCustomerOrder(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(orderService.getOrderByCustomerId(id));
    }

    @GetMapping("/recent/{branchId}")
    public ResponseEntity<List<OrderDTO>> getRecentOrders(@PathVariable Long branchId) throws Exception {
        return ResponseEntity.ok(orderService.getTopFiveRecentOrdersByBranchId(branchId));

    }


}
