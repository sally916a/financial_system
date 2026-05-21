package com.example.financial_system_backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "likelist")
public class LikeList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SN")
    private Long sn;

    @Column(name = "UserID")
    private String userId;

    @Column(name = "ProductNo")
    private Long productNo;

    @Column(name = "PurchaseQuantity")
    private Integer purchaseQuantity;

    @Column(name = "Account")
    private String account;

    @Column(name = "TotalFee")
    private BigDecimal totalFee;

    @Column(name = "TotalAmount")
    private BigDecimal totalAmount;
}