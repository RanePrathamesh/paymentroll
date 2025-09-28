package com.aurionpro.payrollsystem.dto.bankadmin;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class TransactionDto {

	private String transactionId;
    private Long organizationId;
    private String description;
    private String sourceAccountNumber;
    private String destinationAccountNumber;
    private String referenceNumber;
    private String receiverBankName;
    private String receiverIfscCode;
    private Double amount;
    private String receiverHolderName;
    private String paymentMode; // enum
    private String paymentType; // enum
    private String transactionStatus; // enum
    private Timestamp createdAt;
    private Long employeeId;
    private Long vendorId;
}
