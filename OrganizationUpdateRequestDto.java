package com.aurionpro.payrollsystem.dto.bankadmin;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OrganizationUpdateRequestDto {

	private String organizationName;
    private String cinNumber;
    private String email;
    private String phoneNumber;
    private String address;
    private String nicCode;
    private String gstin;
    private String pan;
    private String tan;
    private String epf;
    @Pattern(regexp = "PENDING|APPROVED|REJECTED")
    private String status; 
}
