package com.moneymanager.api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 100, message = "Title must be between 1 and 100 characters")
    @Pattern(regexp = "^[a-zA-Z0-9\\s\\-_,.]+$", message = "Title can only contain letters, numbers, spaces, and basic punctuation")
    private String title;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    @DecimalMin(value = "0.01", message = "Amount must be at least 0.01")
    @DecimalMax(value = "999999999.99", message = "Amount cannot exceed 999,999,999.99")
    private Double amount;

    @NotBlank(message = "Type is required")
    @Pattern(regexp = "income|expense", message = "Type must be either 'income' or 'expense'")
    private String type;
}