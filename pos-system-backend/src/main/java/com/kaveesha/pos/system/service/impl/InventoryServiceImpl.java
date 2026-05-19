package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Mapper.InventoryMapper;
import com.kaveesha.pos.system.models.Branch;
import com.kaveesha.pos.system.models.Inventory;
import com.kaveesha.pos.system.models.Product;
import com.kaveesha.pos.system.payload.dto.InventoryDTO;
import com.kaveesha.pos.system.repository.BranchRepository;
import com.kaveesha.pos.system.repository.InventoryRepository;
import com.kaveesha.pos.system.repository.ProductRepository;
import com.kaveesha.pos.system.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;


    @Override
    public InventoryDTO createInventory(InventoryDTO inventoryDTO) throws Exception {
        Branch branch = branchRepository.findById(inventoryDTO.getBranchId()).orElseThrow(() -> new Exception("branch not found.."));

        Product product = productRepository.findById(inventoryDTO.getProductId()).orElseThrow(() -> new Exception("product not found.."));

        Inventory inventory = InventoryMapper.toEntity(inventoryDTO,branch,product);
        Inventory savedInventory = inventoryRepository.save(inventory);
        return InventoryMapper.toDTO(savedInventory);
    }

    @Override
    public InventoryDTO updateInventory(Long id,InventoryDTO inventoryDTO) throws Exception {
        Inventory existing = inventoryRepository.findById(id).orElseThrow(() -> new Exception("inventory not found"));

        existing.setQuantity(inventoryDTO.getQuantity());
        Inventory updatedInventory = inventoryRepository.save(existing);
        return InventoryMapper.toDTO(updatedInventory);
    }

    @Override
    public void deleteInventory(Long id) throws Exception {
        Inventory existing = inventoryRepository.findById(id).orElseThrow(() -> new Exception("inventory not found"));

        inventoryRepository.delete(existing);
    }

    @Override
    public InventoryDTO getInventoryById(Long id) throws Exception {
        Inventory existing = inventoryRepository.findById(id).orElseThrow(() -> new Exception("inventory not found"));

        return InventoryMapper.toDTO(existing);
    }

    @Override
    public InventoryDTO getInventoryByProductIdAndBranchId(Long productId, Long branchId) {
        Inventory inventory = inventoryRepository.findByProductIdAndBranchId(productId,branchId);
        return InventoryMapper.toDTO(inventory);
    }

    @Override
    public List<InventoryDTO> getAllInventoryByBranchId(Long branchId) {
        List<Inventory> inventories = inventoryRepository.findByBranchId(branchId);

        return inventories.stream().map(InventoryMapper::toDTO).toList();
    }
}
