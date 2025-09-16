package com.usedcars.sales.controller;

import com.usedcars.sales.dto.auth.UserResponse;
import com.usedcars.sales.dto.car.CarResponse;
import com.usedcars.sales.dto.inquiry.InquiryDto;
import com.usedcars.sales.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long userId) {
        adminService.deleteUser(userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cars")
    public ResponseEntity<List<CarResponse>> getAllCars() {
        List<CarResponse> cars = adminService.getAllCars();
        return ResponseEntity.ok(cars);
    }

    @DeleteMapping("/cars/{carId}")
    public ResponseEntity<Map<String, String>> deleteCar(@PathVariable Long carId) {
        adminService.deleteCar(carId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Listing removed by admin");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/inquiries")
    public ResponseEntity<List<InquiryDto>> getAllInquiries() {
        List<InquiryDto> inquiries = adminService.getAllInquiries();
        return ResponseEntity.ok(inquiries);
    }

    @DeleteMapping("/inquiries/{inquiryId}")
    public ResponseEntity<Map<String, String>> deleteInquiry(@PathVariable Long inquiryId) {
        adminService.deleteInquiry(inquiryId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Inquiry removed by admin");
        return ResponseEntity.ok(response);
    }
}
