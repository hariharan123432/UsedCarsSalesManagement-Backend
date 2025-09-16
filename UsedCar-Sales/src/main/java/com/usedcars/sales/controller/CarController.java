package com.usedcars.sales.controller;

import com.usedcars.sales.dto.car.*;
import com.usedcars.sales.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    // -------- List a new car --------
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCar(
            @RequestBody CreateCarRequest request,
            @RequestParam Long userId) {

        CarResponse car = carService.createCar(request, userId);
        Map<String, Object> response = new HashMap<>();
        response.put("id", car.getId());
        response.put("message", "Car listed successfully");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // -------- Get specific car details --------
    @GetMapping("/{carId}")
    public ResponseEntity<CarResponse> getCar(@PathVariable Long carId) {
        CarResponse car = carService.getCarById(carId);
        return ResponseEntity.ok(car);
    }

    // -------- Update car listing --------
    @PutMapping("/{carId}")
    public ResponseEntity<Map<String, String>> updateCar(
            @PathVariable Long carId,
            @RequestBody UpdateCarRequest request) {

        carService.updateCar(carId, request);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Car updated");
        return ResponseEntity.ok(response);
    }

    // -------- Delete a car listing --------
    @DeleteMapping("/{carId}")
    public ResponseEntity<Map<String, String>> deleteCar(@PathVariable Long carId) {
        carService.deleteCar(carId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Listing deleted");
        return ResponseEntity.ok(response);
    }

    // -------- Get all cars --------
    @GetMapping
    public ResponseEntity<List<CarResponse>> getAllCars() {
        List<CarResponse> cars = carService.getAllCars();
        return ResponseEntity.ok(cars);
    }

    @GetMapping("/search")
    public ResponseEntity<List<CarResponse>> searchCars(
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minKm,
            @RequestParam(required = false) Integer maxKm,
            @RequestParam(required = false) String location) {

        List<CarResponse> cars = carService.searchCars(make, model, minPrice, maxPrice, minKm, maxKm, location);
        return ResponseEntity.ok(cars);
    }


    // -------- Update car status (sold/available) --------
    @PutMapping("/{carId}/status")
    public ResponseEntity<Map<String, String>> updateCarStatus(
            @PathVariable Long carId,
            @RequestBody UpdateStatusRequest request) {

        carService.updateStatus(carId, request);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Status updated");
        return ResponseEntity.ok(response);
    }
}
