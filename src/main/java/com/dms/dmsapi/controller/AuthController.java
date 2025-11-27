package com.dms.dmsapi.controller;

import com.dms.dmsapi.common.ApiResponse;
import com.dms.dmsapi.entity.User;
import com.dms.dmsapi.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ApiResponse<User> login(@RequestBody Map<String, String> loginRequest, HttpSession session) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");
        User user = authService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            return ApiResponse.success(user);
        }
        return ApiResponse.error(401, "Invalid credentials");
    }

    @PostMapping("/logout")
    public ApiResponse<String> logout(HttpSession session) {
        session.invalidate();
        return ApiResponse.success("Logged out");
    }

    @GetMapping("/profile")
    public ApiResponse<User> profile(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            return ApiResponse.success(user);
        }
        return ApiResponse.error(401, "Not logged in");
    }
}
