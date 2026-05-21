package com.example.financial_system_backend.service;

import com.example.financial_system_backend.dto.LikeListCreateRequest;
import com.example.financial_system_backend.dto.LikeListResponse;
import com.example.financial_system_backend.entity.LikeList;
import com.example.financial_system_backend.entity.Product;
import com.example.financial_system_backend.repository.LikeListRepository;
import com.example.financial_system_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LikeListService {

    private final LikeListRepository likeListRepository;
    private final ProductRepository productRepository;

    public LikeListService(
            LikeListRepository likeListRepository,
            ProductRepository productRepository
    ) {
        this.likeListRepository = likeListRepository;
        this.productRepository = productRepository;
    }

    public List<LikeListResponse> getLikeList() {
        return likeListRepository.findLikeList();
    }

    public void createLikeList(LikeListCreateRequest request) {
        likeListRepository.createLikeListByProcedure(
                request.getUserId(),
                request.getProductNo(),
                request.getPurchaseQuantity(),
                request.getAccount()
        );
    }

    public void updateLikeList(Long sn, LikeListCreateRequest request) {
        LikeList likeList = likeListRepository.findById(sn)
                .orElseThrow(() -> new RuntimeException("LikeList not found"));

        Product product = productRepository.findById(request.getProductNo())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        BigDecimal price = product.getPrice();
        BigDecimal feeRate = product.getFeeRate();
        BigDecimal quantity = BigDecimal.valueOf(request.getPurchaseQuantity());

        BigDecimal totalFee = price.multiply(quantity).multiply(feeRate);
        BigDecimal totalAmount = price.multiply(quantity).add(totalFee);

        likeList.setProductNo(request.getProductNo());
        likeList.setPurchaseQuantity(request.getPurchaseQuantity());
        likeList.setAccount(request.getAccount());
        likeList.setTotalFee(totalFee);
        likeList.setTotalAmount(totalAmount);

        likeListRepository.save(likeList);
    }

    public void deleteLikeList(Long sn) {
        likeListRepository.deleteById(sn);
    }
}