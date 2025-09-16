package com.usedcars.sales.dto.inquiry;

public class CreateInquiryRequest {
    private Long carId;
    private String message;

    public CreateInquiryRequest() {
    }

    public CreateInquiryRequest(Long carId, String message) {
        this.carId = carId;
        this.message = message;
    }

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
