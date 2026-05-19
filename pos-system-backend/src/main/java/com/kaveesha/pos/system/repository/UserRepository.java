package com.kaveesha.pos.system.repository;

import com.kaveesha.pos.system.domain.UserRole;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    List<User> findByStore(Store store);
    List<User> findByBranchId(Long branchId);

//    List<User> findByStoreIdAndRole(Store store, List<UserRole> roleBranchManager);
}

