package com.bank.banking_system.dto;

import lombok.Data;

@Data
public class TransferRequest {

    private Long fromAccountId;

    private Long toAccountId;

    private double amount;
}
