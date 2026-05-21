package com.example.financial_system_backend.repository;

import com.example.financial_system_backend.dto.LikeListResponse;
import com.example.financial_system_backend.entity.LikeList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LikeListRepository extends JpaRepository<LikeList, Long> {

    List<LikeList> findByProductNo(Long productNo);

    @Query(value = """
    SELECT
        l.SN AS sn,
        l.ProductNo AS productNo,
        p.ProductName AS productName,
        p.Price AS price,
        p.FeeRate AS feeRate,
        l.PurchaseQuantity AS purchaseQuantity,
        l.Account AS account,
        l.TotalFee AS totalFee,
        l.TotalAmount AS totalAmount,
        u.Email AS email
    FROM likelist l
    JOIN product p ON l.ProductNo = p.No
    JOIN user u ON l.UserID = u.UserID
    """, nativeQuery = true)
    List<LikeListResponse> findLikeList();

    @Procedure(procedureName = "sp_create_like_list")
    void createLikeListByProcedure(
            @Param("p_user_id") String userId,
            @Param("p_product_no") Long productNo,
            @Param("p_purchase_quantity") Integer purchaseQuantity,
            @Param("p_account") String account
    );
}