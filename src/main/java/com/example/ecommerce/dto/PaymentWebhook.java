package com.example.ecommerce.dto;

public class PaymentWebhook {

    private String orderId;
    private String status; // SUCCESS or FAILED

    public PaymentWebhook() {
    }

    public PaymentWebhook(String orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
