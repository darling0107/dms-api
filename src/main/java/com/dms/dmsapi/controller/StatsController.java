package com.dms.dmsapi.controller;

import com.dms.dmsapi.common.ApiResponse;
import com.dms.dmsapi.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/stats")
public class StatsController {

    @Autowired
    private StatsService statsService;

    @GetMapping("/summary")
    public ApiResponse<Map<String, Object>> getSummary() {
        return ApiResponse.success(statsService.getSummary());
    }

    @GetMapping("/type")
    public ApiResponse<Map<String, Long>> getTypeStats() {
        return ApiResponse.success(statsService.getTypeStats());
    }

    @GetMapping("/worker")
    public ApiResponse<Map<Long, Long>> getWorkerStats() {
        return ApiResponse.success(statsService.getWorkerStats());
    }
}
