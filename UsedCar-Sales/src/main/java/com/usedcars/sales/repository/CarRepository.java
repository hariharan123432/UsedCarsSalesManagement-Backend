package com.usedcars.sales.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import com.usedcars.sales.entity.Car;
import com.usedcars.sales.entity.User;

public interface CarRepository extends JpaRepository<Car,Long> {
	Page<Car> findAll(Pageable pageable);
	
	List<Car> findBySeller(User seller);
	
	@Query("SELECT c FROM Car c WHERE " +
	        "(:make IS NULL OR LOWER(c.make) LIKE LOWER(CONCAT('%', :make, '%'))) AND " +
	        "(:model IS NULL OR LOWER(c.model) LIKE LOWER(CONCAT('%', :model, '%'))) AND " +
	        "(:minPrice IS NULL OR c.price >= :minPrice) AND " +
	        "(:maxPrice IS NULL OR c.price <= :maxPrice) AND " +
	        "(:minKm IS NULL OR c.kilometersDriven >= :minKm) AND " +
	        "(:maxKm IS NULL OR c.kilometersDriven <= :maxKm) AND " +
	        "(:location IS NULL OR LOWER(c.location) LIKE LOWER(CONCAT('%', :location, '%')))")
	List<Car> searchCars(
	        @Param("make") String make,
	        @Param("model") String model,
	        @Param("minPrice") Double minPrice,
	        @Param("maxPrice") Double maxPrice,
	        @Param("minKm") Integer minKm,
	        @Param("maxKm") Integer maxKm,
	        @Param("location") String location
	);
}