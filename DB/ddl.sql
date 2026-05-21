-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: financial_db
-- ------------------------------------------------------
-- Server version	8.0.46

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `likelist`;
DROP TABLE IF EXISTS `product`;
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
    `UserID` varchar(20) NOT NULL,
    `UserName` varchar(50) DEFAULT NULL,
    `Email` varchar(100) DEFAULT NULL,
    `Account` varchar(20) DEFAULT NULL,
    PRIMARY KEY (`UserID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Table structure for table `product`
--

CREATE TABLE `product` (
   `No` bigint NOT NULL AUTO_INCREMENT,
   `ProductName` varchar(100) NOT NULL,
   `Price` decimal(10,2) NOT NULL,
   `FeeRate` decimal(5,4) NOT NULL,
   PRIMARY KEY (`No`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Table structure for table `likelist`
--

CREATE TABLE `likelist` (
  `SN` bigint NOT NULL AUTO_INCREMENT,
  `UserID` varchar(20) DEFAULT NULL,
  `ProductNo` bigint DEFAULT NULL,
  `PurchaseQuantity` int NOT NULL,
  `Account` varchar(20) NOT NULL,
  `TotalFee` decimal(10,2) DEFAULT NULL,
  `TotalAmount` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`SN`),
  KEY `UserID` (`UserID`),
  KEY `ProductNo` (`ProductNo`),
  CONSTRAINT `likelist_ibfk_1` FOREIGN KEY (`UserID`) REFERENCES `user` (`UserID`),
  CONSTRAINT `likelist_ibfk_2` FOREIGN KEY (`ProductNo`) REFERENCES `product` (`No`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;