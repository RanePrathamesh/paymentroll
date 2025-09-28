package com.aurionpro.payrollsystem.dto.bankadmin;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class PaymentRequestDTO {

	private Long paymentRequestId;
    private String paymentRecipientType; 
    private Double amount;
    private String paymentFileUrl;
    private Timestamp scheduledTime;
    private Long organizationId;
    private Boolean singlePayment;
    private Long employeeId;
    private Long vendorId;
    private String recipientAccountNumber;
    private String recipientBankName;
    private String recipientIfscCode;
    private String status; 
}
