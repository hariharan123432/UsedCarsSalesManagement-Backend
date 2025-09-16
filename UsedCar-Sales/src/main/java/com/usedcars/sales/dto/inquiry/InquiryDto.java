package com.usedcars.sales.dto.inquiry;

public class InquiryDto {
    private Long id;
    private Long carId;
    private Long buyerId;
    private Long sellerId;
    private String message;
    private String response;
    private String status;

    public InquiryDto() {
    }

    public InquiryDto(Long id, Long carId, Long buyerId, Long sellerId,
                      String message, String response,String status) {
        this.id = id;
        
        this.carId = carId;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.message = message;
        this.response = response;
        this.status=status;
    }


	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public Long getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(Long buyerId) {
        this.buyerId = buyerId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
    public String getStatus() {
    	return status;
    }
    
    public void setStatus(String status) {
    	this.status = status;
    }
}
