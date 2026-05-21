INSERT INTO `user` (
    `UserID`,
    `UserName`,
    `Email`,
    `Account`
)
VALUES
    (
        'A1236456789',
        '王小明',
        'test@email.com',
        '1111999666'
    );

INSERT INTO `product` (
    `ProductName`,
    `Price`,
    `FeeRate`
)
VALUES
    ('ETF A', 100.00, 0.0100),
    ('ETF B', 200.00, 0.0200),
    ('ETF C', 300.00, 0.0150);

CALL sp_create_like_list(
    'A1236456789',
    1,
    10,
    '1111999666'
);

CALL sp_create_like_list(
    'A1236456789',
    2,
    5,
    '1111999666'
);