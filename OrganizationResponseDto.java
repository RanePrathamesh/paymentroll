package com.aurionpro.payrollsystem.dto.bankadmin;

import java.sql.Timestamp;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OrganizationResponseDto {

	private Long requestId;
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
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    private List<OrganizationDocumentDTO> documents;
}
