package com.usedcars.sales.controller;

import com.usedcars.sales.dto.inquiry.CreateInquiryRequest;
import com.usedcars.sales.dto.inquiry.InquiryDto;
import com.usedcars.sales.dto.inquiry.RespondInquiryRequest;
import com.usedcars.sales.service.InquiryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    public InquiryController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    // -------- Buyer sends an inquiry --------
    @PostMapping
    public ResponseEntity<Map<String, String>> createInquiry(
            @RequestBody CreateInquiryRequest request,
            @RequestParam Long userId) {
        inquiryService.createInquiry(request, userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Inquiry sent");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // -------- View inquiries made by the current user --------
    @GetMapping("/user")
    public ResponseEntity<List<InquiryDto>> getUserInquiries(@RequestParam Long userId) {
        List<InquiryDto> inquiries = inquiryService.getUserInquiries(userId);
        return ResponseEntity.ok(inquiries);
    }

    // -------- Seller views inquiries for their car --------
    @GetMapping("/car/{carId}")
    public ResponseEntity<List<InquiryDto>> getCarInquiries(
            @PathVariable Long carId,
            @RequestParam Long sellerId) {
        List<InquiryDto> inquiries = inquiryService.getCarInquiries(carId, sellerId);
        return ResponseEntity.ok(inquiries);
    }

    // -------- Seller responds to an inquiry --------
    @PostMapping("/respond/{inquiryId}")
    public ResponseEntity<Map<String, String>> respondToInquiry(
            @PathVariable Long inquiryId,
            @RequestBody RespondInquiryRequest request,
            @RequestParam Long sellerId) {
        inquiryService.respondToInquiry(inquiryId, request, sellerId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Response sent");
        return ResponseEntity.ok(response);
    }
}
