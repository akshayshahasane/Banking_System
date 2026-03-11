package com.bank.banking_system.dto;

import lombok.Data;

@Data
public class DepositRequest {

    private Long accountId;

    private double amount;
}
