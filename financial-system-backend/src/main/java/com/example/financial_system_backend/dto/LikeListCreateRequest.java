package com.example.financial_system_backend.dto;

import lombok.Data;

@Data
public class LikeListCreateRequest {
    private String userId;
    private Long productNo;
    private Integer purchaseQuantity;
    private String account;
}