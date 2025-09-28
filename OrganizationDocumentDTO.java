package com.aurionpro.payrollsystem.dto.bankadmin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OrganizationDocumentDTO {

	private String documentTypeName;
	private String cloudinaryUrl;
}
