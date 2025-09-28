package com.aurionpro.payrollsystem.dto.bankadmin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class AdminActionResponseDto {

	private Long requestId;
	private String status;
	private String updatedAt;

}
