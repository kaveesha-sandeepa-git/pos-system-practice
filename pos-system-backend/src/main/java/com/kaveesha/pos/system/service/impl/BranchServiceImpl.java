package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.Mapper.BranchMapper;
import com.kaveesha.pos.system.models.Branch;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.BranchDTO;
import com.kaveesha.pos.system.repository.BranchRepository;
import com.kaveesha.pos.system.repository.StoreRepository;
import com.kaveesha.pos.system.service.BranchService;
import com.kaveesha.pos.system.service.UserService;
import io.jsonwebtoken.ExpiredJwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.handler.ExceptionHandlingWebHandler;

import javax.swing.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final StoreRepository storeRepository;
    private final UserService userService;
    @Override
    public BranchDTO createBranch(BranchDTO branchDTO) throws UserException {

        User currentUser = userService.getCurrentUser();
        Store store = storeRepository.findByStoreAdminUserId(currentUser.getUserId());

        Branch branch = BranchMapper.toEntity(branchDTO, store);
        Branch result = branchRepository.save(branch);
        return BranchMapper.toDTO(result);
    }

    @Override
    public BranchDTO updateBranch(Long id, BranchDTO branchDTO) throws Exception {
        Branch existing = branchRepository.findById(id).orElseThrow(() -> new Exception("Branch not found"));

        existing.setName(branchDTO.getName());
        existing.setWorkingDays(branchDTO.getWorkingDays());
        existing.setEmail(branchDTO.getEmail());
        existing.setAddress(branchDTO.getAddress());
        existing.setPhone(branchDTO.getPhone());
        existing.setOpenTime(branchDTO.getOpenTime());
        existing.setCloseTime(branchDTO.getCloseTime());
        existing.setUpdatedAt(LocalDateTime.now());

        Branch newbranch = branchRepository.save(existing);

        return BranchMapper.toDTO(newbranch);
    }

    @Override
    public void deleteBranch(Long id) throws Exception {

        Branch existing = branchRepository.findById(id).orElseThrow(
                () -> new Exception("Branch not found")
        );

        branchRepository.delete(existing);

    }

    @Override
    public List<BranchDTO> getAllBranchesByStoreId(Long storeId) {
        List<Branch> branches = branchRepository.findByStoreId(storeId);

        return branches.stream().map(BranchMapper::toDTO).collect(Collectors.toList());

    }

    @Override
    public BranchDTO getBranchById(Long id) throws Exception {

        Branch existing = branchRepository.findById(id).orElseThrow(
                () -> new Exception("Branch not found")
        );

        return BranchMapper.toDTO(existing);


    }
}
