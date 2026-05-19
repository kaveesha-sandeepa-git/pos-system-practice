package com.kaveesha.pos.system.Controller;

import com.kaveesha.pos.system.Exceptions.UserException;
import com.kaveesha.pos.system.Mapper.StoreMapper;
import com.kaveesha.pos.system.domain.StoreStatus;
import com.kaveesha.pos.system.models.Store;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.Response.ApiResponse;
import com.kaveesha.pos.system.payload.dto.StoreDTO;
import com.kaveesha.pos.system.service.StoreService;
import com.kaveesha.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/store")
public class StoreController {

    private final StoreService storeService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<StoreDTO> createStore(
            @RequestBody StoreDTO storeDTO,
            @RequestHeader("Authorization") String jwt) throws UserException {

        User user = userService.getUserFromJwtToken(jwt);

        return ResponseEntity.ok(storeService.createStore(storeDTO, user));

    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDTO> getStoreById(
                @PathVariable Long id
            , @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.getUserFromJwtToken(jwt);

        return ResponseEntity.ok(storeService.getStoreById(id));

    }

    @GetMapping()
    public ResponseEntity<List<StoreDTO>> getAllStore(

            @RequestHeader("Authorization") String jwt) throws Exception {


        return ResponseEntity.ok(storeService.getAllStores());

    }

    @GetMapping("/admin")
    public ResponseEntity<StoreDTO> getStoreByAdmin(

            @RequestHeader("Authorization") String jwt) throws Exception {



        return ResponseEntity.ok(StoreMapper.toDTO(storeService.getStoreByAdmin()));

    }

    @GetMapping("/employee")
    public ResponseEntity<StoreDTO> getStoreByEmployee(

            @RequestHeader("Authorization") String jwt) throws Exception {



        return ResponseEntity.ok(storeService.getStoreByEmployee());

    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDTO> updateStore(
            @PathVariable Long id, @RequestBody StoreDTO storeDTO

    ) throws UserException {
        return ResponseEntity.ok(storeService.updateStore(id,storeDTO));
    }

    @PutMapping("/{id}/moderate")
    public ResponseEntity<StoreDTO> moderateStore(
            @PathVariable Long id,@RequestBody StoreStatus status

    ) throws Exception {
        return ResponseEntity.ok(storeService.moderateStore(id,status));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStore(
            @PathVariable Long id

    ) throws UserException {

        storeService.deleteStore(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("store deleted Successfully  ");


        return ResponseEntity.ok(apiResponse);
    }








}
