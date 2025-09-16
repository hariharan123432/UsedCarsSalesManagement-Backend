package com.usedcars.sales.dto.inquiry;

public class RespondInquiryRequest {
    private String responseMessage;

    public RespondInquiryRequest() {
    }

    public RespondInquiryRequest(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
}
