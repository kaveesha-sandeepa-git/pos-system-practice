package com.kaveesha.pos.system.repository;

import com.kaveesha.pos.system.models.Branch;
import com.kaveesha.pos.system.payload.dto.BranchDTO;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findByStoreId(Long storeId);

}
