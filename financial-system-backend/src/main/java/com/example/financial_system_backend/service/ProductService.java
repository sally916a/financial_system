package com.example.financial_system_backend.service;

import com.example.financial_system_backend.entity.LikeList;
import com.example.financial_system_backend.entity.Product;
import com.example.financial_system_backend.repository.LikeListRepository;
import com.example.financial_system_backend.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final LikeListRepository likeListRepository;

    public ProductService(ProductRepository productRepository, LikeListRepository likeListRepository) {
        this.productRepository = productRepository;
        this.likeListRepository = likeListRepository;
    }

    // 查詢
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    // 新增
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // 編輯
    @Transactional
    public Product updateProduct(Long no, Product product) {
        Product existingProduct = productRepository.findById(no)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setFeeRate(product.getFeeRate());

        Product savedProduct = productRepository.save(existingProduct);

        List<LikeList> likeLists = likeListRepository.findByProductNo(no);

        for (LikeList likeList : likeLists) {
            BigDecimal quantity = BigDecimal.valueOf(likeList.getPurchaseQuantity());

            BigDecimal totalFee = savedProduct.getPrice()
                    .multiply(quantity)
                    .multiply(savedProduct.getFeeRate());

            BigDecimal totalAmount = savedProduct.getPrice()
                    .multiply(quantity)
                    .add(totalFee);

            likeList.setTotalFee(totalFee);
            likeList.setTotalAmount(totalAmount);
        }

        likeListRepository.saveAll(likeLists);

        return savedProduct;
    }

    // 刪除
    public void deleteProduct(Long no) {
        productRepository.deleteById(no);
    }
}