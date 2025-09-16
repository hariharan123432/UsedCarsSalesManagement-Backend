package com.usedcars.sales.service;

import com.usedcars.sales.dto.auth.UserResponse;
import com.usedcars.sales.dto.car.CarResponse;
import com.usedcars.sales.dto.inquiry.InquiryDto;

import java.util.List;

public interface AdminService {

   
    List<UserResponse> getAllUsers();
    void deleteUser(Long userId);

    List<CarResponse> getAllCars();
    void deleteCar(Long carId);

    List<InquiryDto> getAllInquiries();
    void deleteInquiry(Long inquiryId);
}
