package com.usedcars.sales.repository;

import com.usedcars.sales.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {

    // Fetch all inquiries by buyer
    List<Inquiry> findByBuyerId(Long buyerId);

    // Fetch all inquiries for a given car
    List<Inquiry> findByCarId(Long carId);
}
