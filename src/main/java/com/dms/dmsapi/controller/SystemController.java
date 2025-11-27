package com.dms.dmsapi.controller;

import com.dms.dmsapi.common.ApiResponse;
import com.dms.dmsapi.entity.FaultType;
import com.dms.dmsapi.entity.User;
import com.dms.dmsapi.repository.FaultTypeRepository;
import com.dms.dmsapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SystemController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FaultTypeRepository faultTypeRepository;

    // User Management
    @PostMapping("/user")
    public ApiResponse<User> createUser(@RequestBody User user) {
        return ApiResponse.success(userRepository.save(user));
    }

    @DeleteMapping("/user/{id}")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ApiResponse.success("User deleted");
    }

    @PutMapping("/user/{id}")
    public ApiResponse<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return ApiResponse.success(userRepository.save(user));
    }

    // Dictionary Management
    @GetMapping("/dict/fault_type")
    public ApiResponse<List<FaultType>> getFaultTypes() {
        return ApiResponse.success(faultTypeRepository.findAll());
    }

    @PostMapping("/dict/fault_type")
    public ApiResponse<FaultType> createFaultType(@RequestBody FaultType faultType) {
        return ApiResponse.success(faultTypeRepository.save(faultType));
    }

    @PutMapping("/dict/fault_type/{id}")
    public ApiResponse<FaultType> updateFaultType(@PathVariable Long id, @RequestBody FaultType faultType) {
        faultType.setId(id);
        return ApiResponse.success(faultTypeRepository.save(faultType));
    }

    @DeleteMapping("/dict/fault_type/{id}")
    public ApiResponse<String> deleteFaultType(@PathVariable Long id) {
        faultTypeRepository.deleteById(id);
        return ApiResponse.success("Fault type deleted");
    }
}
