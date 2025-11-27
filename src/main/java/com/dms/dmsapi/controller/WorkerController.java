package com.dms.dmsapi.controller;

import com.dms.dmsapi.common.ApiResponse;
import com.dms.dmsapi.entity.Repair;
import com.dms.dmsapi.entity.User;
import com.dms.dmsapi.service.RepairService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/worker")
public class WorkerController {

    @Autowired
    private RepairService repairService;

    @GetMapping("/tasks")
    public ApiResponse<List<Repair>> getMyTasks(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return ApiResponse.error(401, "Not logged in");
        }
        return ApiResponse.success(repairService.getWorkerTasks(user.getId()));
    }

    @PutMapping("/task/{id}/accept")
    public ApiResponse<String> acceptTask(@PathVariable Long id) {
        // Assuming accept just means acknowledging, but status might already be
        // ASSIGNED.
        // Or maybe we change to WORKING directly?
        // Requirement says: Accept -> Working -> Done
        // Let's assume Accept keeps it ASSIGNED or moves to WORKING?
        // Let's say Accept -> WORKING for simplicity or just acknowledge.
        // Actually requirement says: Accept, Update to Working, Done.
        // So Accept might be a state? But we only have ASSIGNED, WORKING.
        // Let's assume Accept -> WORKING.
        if (repairService.updateRepairStatus(id, Repair.Status.WORKING)) {
            return ApiResponse.success("Task accepted");
        }
        return ApiResponse.error(400, "Update failed");
    }

    @PutMapping("/task/{id}/working")
    public ApiResponse<String> startWorking(@PathVariable Long id) {
        if (repairService.updateRepairStatus(id, Repair.Status.WORKING)) {
            return ApiResponse.success("Task status updated to WORKING");
        }
        return ApiResponse.error(400, "Update failed");
    }

    @PutMapping("/task/{id}/done")
    public ApiResponse<String> completeTask(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String photoUrl = body.get("photoUrl");
        if (repairService.completeRepair(id, photoUrl)) {
            return ApiResponse.success("Task completed");
        }
        return ApiResponse.error(400, "Update failed");
    }
}
