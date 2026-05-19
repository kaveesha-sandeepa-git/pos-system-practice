package com.kaveesha.pos.system.repository;

import com.kaveesha.pos.system.models.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {

    Store findByStoreAdminUserId(Long adminId );

}
