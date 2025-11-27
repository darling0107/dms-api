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
@RequestMapping("/repair")
public class RepairController {

    @Autowired
    private RepairService repairService;

    @PostMapping
    public ApiResponse<Repair> createRepair(@RequestBody Repair repair, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return ApiResponse.error(401, "Not logged in");
        }
        repair.setStudentId(user.getId());
        return ApiResponse.success(repairService.createRepair(repair));
    }

    @GetMapping
    public ApiResponse<List<Repair>> getMyRepairs(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return ApiResponse.error(401, "Not logged in");
        }
        return ApiResponse.success(repairService.getRepairsByStudent(user.getId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<Repair> getRepair(@PathVariable Long id) {
        return repairService.getRepairById(id)
                .map(ApiResponse::success)
                .orElse(ApiResponse.error(404, "Repair not found"));
    }

    @PutMapping("/{id}/cancel")
    public ApiResponse<String> cancelRepair(@PathVariable Long id) {
        if (repairService.cancelRepair(id)) {
            return ApiResponse.success("Repair cancelled");
        }
        return ApiResponse.error(400, "Cannot cancel repair");
    }

    @Autowired
    private com.dms.dmsapi.service.CommentService commentService;

    @PutMapping("/{id}/verify")
    public ApiResponse<String> verifyRepair(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        Boolean isQualified = body.get("qualified");
        if (isQualified == null) {
            return ApiResponse.error(400, "Missing qualified parameter");
        }
        if (commentService.verifyRepair(id, isQualified)) {
            return ApiResponse.success("Repair verified");
        }
        return ApiResponse.error(400, "Verification failed");
    }

    @PostMapping("/{id}/comment")
    public ApiResponse<com.dms.dmsapi.entity.Comment> commentRepair(@PathVariable Long id,
            @RequestBody com.dms.dmsapi.entity.Comment comment) {
        comment.setRepairId(id);
        return ApiResponse.success(commentService.addComment(comment));
    }
}
