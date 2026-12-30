-- MySQL dump 10.13  Distrib 8.4.13, for Win64 (x86_64)
--
-- Host: localhost    Database: loan_management_system_api
-- ------------------------------------------------------
-- Server version	8.4.13

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `loan_management_system_api`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `loan_management_system_api` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `loan_management_system_api`;

--
-- Table structure for table `borrower_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrower_audit_logs` (
  `BALLogID` int NOT NULL AUTO_INCREMENT,
  `BAL_BCSSetID` int NOT NULL,
  `BALFieldChanged` varchar(100) NOT NULL,
  `BALOldValue` text,
  `BALNewValue` text NOT NULL,
  PRIMARY KEY (`BALLogID`),
  KEY `BAL_BCSSetID` (`BAL_BCSSetID`),
  CONSTRAINT `borrower_audit_logs_ibfk_1` FOREIGN KEY (`BAL_BCSSetID`) REFERENCES `borrower_change_sets` (`BCSSetID`)
) ENGINE=InnoDB AUTO_INCREMENT=1300001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `borrower_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrower_change_sets` (
  `BCSSetID` int NOT NULL AUTO_INCREMENT,
  `BCSBorrowerID` int NOT NULL,
  `BCSDateOfUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `BCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`BCSSetID`),
  KEY `BCSBorrowerID` (`BCSBorrowerID`),
  CONSTRAINT `borrower_change_sets_ibfk_1` FOREIGN KEY (`BCSBorrowerID`) REFERENCES `borrowers` (`borrowerID`)
) ENGINE=InnoDB AUTO_INCREMENT=1200001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `borrowers`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `borrowers` (
  `borrowerID` int NOT NULL AUTO_INCREMENT,
  `borrowerName` varchar(100) NOT NULL,
  `borrowerBirthday` date NOT NULL,
  `borrowerGender` char(1) DEFAULT NULL,
  `borrowerAddress` varchar(255) DEFAULT NULL,
  `borrowerPhoneNo` varchar(20) NOT NULL,
  `borrowerEmailAddress` varchar(50) DEFAULT NULL,
  `borrowerStatus` varchar(30) NOT NULL DEFAULT 'INACTIVE',
  `borrowerDateOfCreation` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `borrowerLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`borrowerID`),
  UNIQUE KEY `uq_borrower_phone_no` (`borrowerPhoneNo`),
  UNIQUE KEY `uq_borrower_email_address` (`borrowerEmailAddress`),
  CONSTRAINT `chk_borrower_gender` CHECK ((`borrowerGender` in (_utf8mb4'M',_utf8mb4'F'))),
  CONSTRAINT `chk_borrower_status` CHECK ((`borrowerStatus` in (_utf8mb4'ACTIVE',_utf8mb4'INACTIVE')))
) ENGINE=InnoDB AUTO_INCREMENT=1100001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loan_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loan_audit_logs` (
  `LALLogID` int NOT NULL AUTO_INCREMENT,
  `LAL_LCSSetID` int NOT NULL,
  `LALFieldChanged` varchar(100) NOT NULL,
  `LALOldValue` text,
  `LALNewValue` text NOT NULL,
  PRIMARY KEY (`LALLogID`),
  KEY `LAL_LCSSetID` (`LAL_LCSSetID`),
  CONSTRAINT `loan_audit_logs_ibfk_1` FOREIGN KEY (`LAL_LCSSetID`) REFERENCES `loan_change_sets` (`LCSSetID`)
) ENGINE=InnoDB AUTO_INCREMENT=2300001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loan_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loan_change_sets` (
  `LCSSetID` int NOT NULL AUTO_INCREMENT,
  `LCSLoanID` int NOT NULL,
  `LCSDateOfUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `LCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`LCSSetID`),
  KEY `LCSLoanID` (`LCSLoanID`),
  CONSTRAINT `loan_change_sets_ibfk_1` FOREIGN KEY (`LCSLoanID`) REFERENCES `loans` (`loanID`)
) ENGINE=InnoDB AUTO_INCREMENT=2200001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `loans`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loans` (
  `loanID` int NOT NULL AUTO_INCREMENT,
  `loanBorrowerID` int NOT NULL,
  `loanPrincipalAmount` decimal(12,2) NOT NULL,
  `loanInterestType` varchar(20) NOT NULL,
  `loanInterestRate` decimal(5,2) NOT NULL,
  `loanNumberInYears` decimal(5,2) NOT NULL,
  `loanStatus` varchar(30) NOT NULL DEFAULT 'ACTIVE',
  `loanDateOfCreation` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `loanLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`loanID`),
  KEY `fk_loan_borrower_ID` (`loanBorrowerID`),
  CONSTRAINT `fk_loan_borrower_ID` FOREIGN KEY (`loanBorrowerID`) REFERENCES `borrowers` (`borrowerID`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_loan_interest_type` CHECK ((`loanInterestType` in (_utf8mb4'SIMPLE',_utf8mb4'COMPOUND'))),
  CONSTRAINT `chk_loan_status` CHECK ((`loanStatus` in (_utf8mb4'ACTIVE',_utf8mb4'PENDING',_utf8mb4'FULLY PAID',_utf8mb4'CANCELLED',_utf8mb4'DEFAULTED')))
) ENGINE=InnoDB AUTO_INCREMENT=2100001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payment_audit_logs`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_audit_logs` (
  `PALLogID` int NOT NULL AUTO_INCREMENT,
  `PAL_PCSSetID` int NOT NULL,
  `PALFieldChanged` varchar(100) NOT NULL,
  `PALOldValue` text,
  `PALNewValue` text NOT NULL,
  PRIMARY KEY (`PALLogID`),
  KEY `PAL_PCSSetID` (`PAL_PCSSetID`),
  CONSTRAINT `payment_audit_logs_ibfk_1` FOREIGN KEY (`PAL_PCSSetID`) REFERENCES `payment_change_sets` (`PCSSetID`)
) ENGINE=InnoDB AUTO_INCREMENT=3300001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payment_change_sets`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_change_sets` (
  `PCSSetID` int NOT NULL AUTO_INCREMENT,
  `PCSPaymentID` int NOT NULL,
  `PCSDateOfUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `PCSModifiedBy` varchar(50) DEFAULT 'Admin',
  PRIMARY KEY (`PCSSetID`),
  KEY `PCSPaymentID` (`PCSPaymentID`),
  CONSTRAINT `payment_change_sets_ibfk_1` FOREIGN KEY (`PCSPaymentID`) REFERENCES `payments` (`paymentID`)
) ENGINE=InnoDB AUTO_INCREMENT=3200001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `payments`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payments` (
  `paymentID` int NOT NULL AUTO_INCREMENT,
  `paymentTitle` varchar(100) NOT NULL,
  `paymentLoanID` int NOT NULL,
  `paymentAmount` decimal(12,2) NOT NULL,
  `paymentMethod` varchar(30) NOT NULL,
  `paymentDateOfCreation` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `paymentLatestUpdate` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`paymentID`),
  KEY `fk_payment_loan_ID` (`paymentLoanID`),
  CONSTRAINT `fk_payment_loan_ID` FOREIGN KEY (`paymentLoanID`) REFERENCES `loans` (`loanID`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3100001 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-30 18:17:04
