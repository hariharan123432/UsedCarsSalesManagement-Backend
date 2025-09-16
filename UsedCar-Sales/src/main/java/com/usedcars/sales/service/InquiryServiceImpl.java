package com.usedcars.sales.service;

import com.usedcars.sales.dto.inquiry.CreateInquiryRequest;
import com.usedcars.sales.dto.inquiry.InquiryDto;
import com.usedcars.sales.dto.inquiry.RespondInquiryRequest;
import com.usedcars.sales.entity.Car;
import com.usedcars.sales.entity.Inquiry;
import com.usedcars.sales.entity.User;
import com.usedcars.sales.repository.CarRepository;
import com.usedcars.sales.repository.InquiryRepository;
import com.usedcars.sales.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InquiryServiceImpl implements InquiryService {

    private final InquiryRepository inquiryRepository;
    private final CarRepository carRepository;
    private final UserRepository userRepository;

    public InquiryServiceImpl(InquiryRepository inquiryRepository,
                              CarRepository carRepository,
                              UserRepository userRepository) {
        this.inquiryRepository = inquiryRepository;
        this.carRepository = carRepository;
        this.userRepository = userRepository;
    }

    @Override
    public InquiryDto createInquiry(CreateInquiryRequest request, Long buyerId) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Inquiry inquiry = new Inquiry();
        inquiry.setCar(car);
        inquiry.setBuyer(buyer);
        inquiry.setMessage(request.getMessage());
        inquiry.setStatus(Inquiry.Status.PENDING);

        Inquiry saved = inquiryRepository.save(inquiry);

        return mapToDto(saved);
    }

    @Override
    public InquiryDto respondToInquiry(Long inquiryId, RespondInquiryRequest request, Long sellerId) {
        Inquiry inquiry = inquiryRepository.findById(inquiryId)
                .orElseThrow(() -> new RuntimeException("Inquiry not found"));

        if (!inquiry.getCar().getSeller().getId().equals(sellerId)) {
            throw new RuntimeException("Forbidden: Not your car");
        }

        inquiry.setResponse(request.getResponseMessage());
        inquiry.setStatus(Inquiry.Status.RESPONDED);

        Inquiry updated = inquiryRepository.save(inquiry);

        return mapToDto(updated);
    }

    @Override
    public List<InquiryDto> getUserInquiries(Long buyerId) {
        return inquiryRepository.findByBuyerId(buyerId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InquiryDto> getCarInquiries(Long carId, Long sellerId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!car.getSeller().getId().equals(sellerId)) {
            throw new RuntimeException("Forbidden: Not your car");
        }

        return inquiryRepository.findByCarId(carId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private InquiryDto mapToDto(Inquiry inquiry) {
        return new InquiryDto(
                inquiry.getInquiryId(),
                inquiry.getCar() != null ? inquiry.getCar().getId() : null,
                inquiry.getBuyer() != null ? inquiry.getBuyer().getId() : null,
                inquiry.getCar() != null && inquiry.getCar().getSeller() != null
                        ? inquiry.getCar().getSeller().getId() : null,
                inquiry.getMessage(),
                inquiry.getResponse(),
                inquiry.getStatus() != null ? inquiry.getStatus().name() : null
        );
    }
}
