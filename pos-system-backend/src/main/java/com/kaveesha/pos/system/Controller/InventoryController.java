package com.kaveesha.pos.system.Controller;

import com.kaveesha.pos.system.payload.Response.ApiResponse;
import com.kaveesha.pos.system.payload.dto.InventoryDTO;
import com.kaveesha.pos.system.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<InventoryDTO> createInventory(@RequestBody InventoryDTO inventoryDTO) throws Exception {

        return ResponseEntity.ok(inventoryService.createInventory(inventoryDTO));
    }


    @PutMapping("/{id}")
    public ResponseEntity<InventoryDTO> updateInventory(@PathVariable Long id, @RequestBody InventoryDTO inventoryDTO) throws Exception {

        return ResponseEntity.ok(inventoryService.updateInventory(id, inventoryDTO));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) throws Exception {
        inventoryService.deleteInventory(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Successfully deleted inventory");

        return ResponseEntity.ok(apiResponse);

    }


    @GetMapping("/branch/{branchId}/product/{productId}")
    public ResponseEntity<InventoryDTO> getInventoryByProductIdAndBranchId(@PathVariable Long branchId, @PathVariable Long productId) throws Exception {

        return ResponseEntity.ok(inventoryService.getInventoryByProductIdAndBranchId(productId,branchId));
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<InventoryDTO>> getInventoryByBranch(@PathVariable Long branchId) throws Exception {

        return ResponseEntity.ok(inventoryService.getAllInventoryByBranchId(branchId));
    }


}
