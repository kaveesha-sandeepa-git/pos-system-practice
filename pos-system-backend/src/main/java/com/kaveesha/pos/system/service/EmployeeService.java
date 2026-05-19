package com.kaveesha.pos.system.service;

import com.kaveesha.pos.system.domain.UserRole;
import com.kaveesha.pos.system.models.User;
import com.kaveesha.pos.system.payload.dto.UserDto;
import com.kaveesha.pos.system.repository.UserRepository;

import java.util.List;

public interface EmployeeService {

    UserDto createStoreEmployee(UserDto employee,Long storeId) throws Exception;

    UserDto createBranchEmployee(UserDto employee,Long branchId) throws Exception;

    User updateEmployee(Long employeeId,UserDto employeeDetails) throws Exception;

    void deleteEmployee(Long employeeId) throws Exception;

    List<UserDto> findStoreEmployees(Long storeId, UserRole role) throws Exception;
    List<UserDto> findBranchEmployees(Long branchId, UserRole role) throws Exception;


}
