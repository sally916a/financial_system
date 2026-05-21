DELIMITER //

CREATE PROCEDURE sp_create_like_list(
    IN p_user_id VARCHAR(20),
    IN p_product_no BIGINT,
    IN p_purchase_quantity INT,
    IN p_account VARCHAR(20)
)
BEGIN
    DECLARE v_price DECIMAL(10,2);
    DECLARE v_fee_rate DECIMAL(5,4);
    DECLARE v_total_fee DECIMAL(10,2);
    DECLARE v_total_amount DECIMAL(10,2);

SELECT Price, FeeRate
INTO v_price, v_fee_rate
FROM product
WHERE No = p_product_no;

SET v_total_fee = v_price * p_purchase_quantity * v_fee_rate;
    SET v_total_amount = (v_price * p_purchase_quantity) + v_total_fee;

INSERT INTO likelist (
    UserID,
    ProductNo,
    PurchaseQuantity,
    Account,
    TotalFee,
    TotalAmount
)
VALUES (
           p_user_id,
           p_product_no,
           p_purchase_quantity,
           p_account,
           v_total_fee,
           v_total_amount
       );
END //

DELIMITER ;