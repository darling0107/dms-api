package com.dms.dmsapi.controller;

import com.dms.dmsapi.common.ApiResponse;
import com.dms.dmsapi.entity.Repair;
import com.dms.dmsapi.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dispatch")
public class DispatchController {

    @Autowired
    private RepairService repairService;

    @GetMapping("/pending")
    public ApiResponse<List<Repair>> getPendingRepairs() {
        return ApiResponse.success(repairService.getPendingRepairs());
    }

    @PostMapping("/{repairId}")
    public ApiResponse<String> manualDispatch(@PathVariable Long repairId, @RequestBody Map<String, Long> body) {
        Long workerId = body.get("workerId");
        if (repairService.dispatchRepair(repairId, workerId)) {
            return ApiResponse.success("Dispatch successful");
        }
        return ApiResponse.error(400, "Dispatch failed");
    }

    @PostMapping("/auto")
    public ApiResponse<String> autoDispatch() {
        int count = repairService.autoDispatch();
        return ApiResponse.success("Auto dispatched " + count + " repairs");
    }
}
