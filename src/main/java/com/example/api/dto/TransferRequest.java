package com.example.api.dto;

import java.math.BigDecimal;

public class TransferRequest {
    private Long senderId;
    private Long receiverId;
    private BigDecimal amount;

    // Getters
    public Long getSenderId() { return senderId; }
    public Long getReceiverId() { return receiverId; }
    public BigDecimal getAmount() { return amount; }

    // Setters
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}