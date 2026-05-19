package com.kaveesha.pos.system.service.impl;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.Mapper.StoreMapper;
import com.kaveesha.pos.system.domain.StoreStatus;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.StoreContact;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.StoreDTO;
import com.kaveesha.pos.system.repository.StoreRepository;
import com.kaveesha.pos.system.service.StoreService;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.hibernate.sql.exec.ExecutionException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final UserService userService;
//    private final


    @Override
    public StoreDTO createStore(StoreDTO storeDTO, User user) {

        Store store = StoreMapper.toEntity(storeDTO, user);

        return StoreMapper.toDTO(storeRepository.save(store));
    }

    @Override
    public StoreDTO getStoreById(Long id) throws Exception {
        Store Store = storeRepository.findById(id).orElseThrow(
                () -> new Exception("Store not found")
        );


        return StoreMapper.toDTO(Store);
    }

    @Override
    public List<StoreDTO> getAllStores() {
        List<Store> dtos = storeRepository.findAll();
        return dtos.stream().map(StoreMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public Store getStoreByAdmin() throws UserException {

        User admin = userService.getCurrentUser();

        return storeRepository.findByStoreAdminUserId(admin.getUserId());
    }

    @Override
    public StoreDTO updateStore(Long id, StoreDTO storeDTO) throws UserException {
        User currentUser = userService.getCurrentUser();

        Store existingStore = storeRepository.findByStoreAdminUserId(currentUser.getUserId());

        if(existingStore == null) {
            throw new UserException("Store not found");
        }

        existingStore.setBrand(storeDTO.getBrand());
        existingStore.setDescription(storeDTO.getDescription());

        if(storeDTO.getStoreType() != null) {
            existingStore.setStoreType(storeDTO.getStoreType());
        }

        if(storeDTO.getContact() != null) {
            StoreContact contact = StoreContact.builder()
                    .address(storeDTO.getContact().getAddress())
                    .phone(storeDTO.getContact().getPhone())
                    .email(storeDTO.getContact().getEmail())
                    .build();
            existingStore.setContact(contact);
        }

        Store updatedStore = storeRepository.save(existingStore);



        return StoreMapper.toDTO(updatedStore);
    }

    @Override
    public StoreDTO moderateStore(Long id, StoreStatus status) throws Exception {

        Store store = storeRepository.findById(id).orElseThrow(()-> new Exception("Store not found"));

        store.setStatus(status);
        Store updatedStore = storeRepository.save(store);

        return StoreMapper.toDTO(updatedStore);
    }

    @Override
    public void deleteStore(Long id) throws UserException {

        Store store = getStoreByAdmin();

        storeRepository.delete(store);
    }

    @Override
    public StoreDTO getStoreByEmployee() throws UserException {

        User currentUser = userService.getCurrentUser();

        if(currentUser == null){
            throw new UserException("you don't have permission to access this store");
        }
        return StoreMapper.toDTO(currentUser.getStore());
    }


}
