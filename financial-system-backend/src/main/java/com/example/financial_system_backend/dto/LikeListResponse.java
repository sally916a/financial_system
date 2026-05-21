package com.example.financial_system_backend.dto;

import java.math.BigDecimal;

public interface LikeListResponse {
    Long getSn();
    Long getProductNo();
    String getProductName();
    BigDecimal getPrice();
    BigDecimal getFeeRate();
    Integer getPurchaseQuantity();
    String getAccount();
    BigDecimal getTotalFee();
    BigDecimal getTotalAmount();
    String getEmail();
}