package com.usedcars.sales.service;

import com.usedcars.sales.dto.auth.UserResponse;
import com.usedcars.sales.dto.car.CarResponse;
import com.usedcars.sales.dto.inquiry.InquiryDto;
import com.usedcars.sales.entity.Car;
import com.usedcars.sales.entity.Inquiry;
import com.usedcars.sales.entity.User;
import com.usedcars.sales.repository.CarRepository;
import com.usedcars.sales.repository.InquiryRepository;
import com.usedcars.sales.repository.UserRepository;
import com.usedcars.sales.service.AdminService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final InquiryRepository inquiryRepository;

    public AdminServiceImpl(UserRepository userRepository, CarRepository carRepository, InquiryRepository inquiryRepository) {
        this.userRepository = userRepository;
        this.carRepository = carRepository;
        this.inquiryRepository = inquiryRepository;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getRole() != null ? user.getRole().name() : null
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    // -------- Cars --------
    @Override
    public List<CarResponse> getAllCars() {
        return carRepository.findAll().stream()
                .map(car -> new CarResponse(
                        car.getId(),
                        car.getMake(),
                        car.getModel(),
                        car.getYear(),
                        car.getKilometersDriven(),
                        car.getTitle(),
                        car.getDescription(),
                        car.getPrice(),
                        car.getLocation(),
                        car.getStatus()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCar(Long carId) {
        carRepository.deleteById(carId);
    }

    // -------- Inquiries --------
    @Override
    public List<InquiryDto> getAllInquiries() {
        return inquiryRepository.findAll().stream()
                .map(inquiry -> new InquiryDto(
                        inquiry.getInquiryId(),
                        inquiry.getCar() != null ? inquiry.getCar().getId() : null,
                        inquiry.getBuyer() != null ? inquiry.getBuyer().getId() : null,
                        inquiry.getCar() != null && inquiry.getCar().getSeller() != null
                                ? inquiry.getCar().getSeller().getId() : null,
                        inquiry.getMessage(),
                        inquiry.getResponse(),
                        inquiry.getStatus() != null ? inquiry.getStatus().name() : null
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteInquiry(Long inquiryId) {
        inquiryRepository.deleteById(inquiryId);
    }
}
