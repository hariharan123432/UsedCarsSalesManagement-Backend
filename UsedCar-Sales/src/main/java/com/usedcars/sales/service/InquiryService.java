package com.usedcars.sales.service;

import com.usedcars.sales.dto.inquiry.CreateInquiryRequest;
import com.usedcars.sales.dto.inquiry.InquiryDto;
import com.usedcars.sales.dto.inquiry.RespondInquiryRequest;

import java.util.List;

public interface InquiryService {

    InquiryDto createInquiry(CreateInquiryRequest request, Long buyerId);

    List<InquiryDto> getUserInquiries(Long userId);

    List<InquiryDto> getCarInquiries(Long carId, Long sellerId);

    InquiryDto respondToInquiry(Long inquiryId, RespondInquiryRequest request, Long sellerId);
}
