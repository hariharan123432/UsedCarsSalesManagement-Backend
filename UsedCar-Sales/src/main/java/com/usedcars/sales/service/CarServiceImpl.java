package com.usedcars.sales.service;

import com.usedcars.sales.dto.car.*;
import com.usedcars.sales.entity.Car;
import com.usedcars.sales.entity.User;
import com.usedcars.sales.repository.CarRepository;
import com.usedcars.sales.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;
    
    public CarServiceImpl(CarRepository carRepository, UserRepository userRepository) {
        this.carRepository = carRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CarResponse createCar(CreateCarRequest request, Long userId) {
        User seller = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Car car = new Car();
        car.setMake(request.getMake());
        car.setModel(request.getModel());
        car.setYear(request.getYear());
        car.setKilometersDriven(request.getKilometersDriven());
        car.setTitle(request.getTitle());
        car.setDescription(request.getDescription());
        car.setPrice(request.getPrice());
        car.setLocation(request.getLocation());
        car.setStatus("AVAILABLE");
        car.setSeller(seller);

        carRepository.save(car);
        return mapToResponse(car);
    }

    @Override
    public CarResponse updateCar(Long carId, UpdateCarRequest request) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        car.setTitle(request.getTitle());
        car.setDescription(request.getDescription());
        car.setPrice(request.getPrice());
        car.setLocation(request.getLocation());

        carRepository.save(car);
        return mapToResponse(car);
    }

    @Override
    public CarResponse updateStatus(Long carId, UpdateStatusRequest request) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        car.setStatus(request.getStatus());
        carRepository.save(car);
        return mapToResponse(car);
    }

    @Override
    public void deleteCar(Long carId) {
        carRepository.deleteById(carId);
    }

    @Override
    public CarResponse getCarById(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        return mapToResponse(car);
    }

    @Override
    public List<CarResponse> getAllCars() {
        return carRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }




    @Override
    public List<CarResponse> searchCars(String make, String model, Double minPrice, Double maxPrice,
                                        Integer minKm, Integer maxKm, String location) {
        return carRepository.searchCars(make, model, minPrice, maxPrice, minKm, maxKm, location)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    private CarResponse mapToResponse(Car car) {
        return new CarResponse(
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
        );
    }


	
}



