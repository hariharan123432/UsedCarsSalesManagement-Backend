package com.usedcars.sales.service;

import com.usedcars.sales.dto.car.*;

import java.util.List;

public interface CarService {
    CarResponse createCar(CreateCarRequest request, Long userId);
    CarResponse updateCar(Long carId, UpdateCarRequest request);
    CarResponse updateStatus(Long carId, UpdateStatusRequest request);
    void deleteCar(Long carId);
    CarResponse getCarById(Long carId);
    List<CarResponse> getAllCars();
    List<CarResponse> searchCars(
            String make,
            String model,
            Double minPrice,
            Double maxPrice,
            Integer minKm,
            Integer maxKm,
            String location
    );
}
