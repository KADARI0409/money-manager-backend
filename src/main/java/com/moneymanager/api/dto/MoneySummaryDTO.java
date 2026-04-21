package com.moneymanager.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoneySummaryDTO {
    private Double totalIncome;
    private Double totalExpenses;
    private Double balance;
}