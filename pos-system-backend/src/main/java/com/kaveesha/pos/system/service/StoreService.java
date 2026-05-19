package com.kaveesha.pos.system.service;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.domain.StoreStatus;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.StoreDTO;

import java.util.List;


public interface StoreService {

    StoreDTO createStore(StoreDTO storeDTO, User user);
    StoreDTO getStoreById(Long id) throws Exception;
    List<StoreDTO> getAllStores();
    Store getStoreByAdmin() throws UserException;
    StoreDTO updateStore(Long id,StoreDTO storeDTO) throws UserException;
    void deleteStore(Long id) throws UserException;
    StoreDTO getStoreByEmployee() throws UserException;

    StoreDTO moderateStore(Long id, StoreStatus status) throws Exception;
}
