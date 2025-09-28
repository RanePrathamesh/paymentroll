package com.aurionpro.payrollsystem.dto.bankadmin;

import jakarta.validation.constraints.*;

public class AdminActionDTO {

    @NotBlank(message = "Status must be provided")
    private String status;

   
}
