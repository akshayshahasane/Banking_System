package com.bank.banking_system.dto;

import lombok.Data;

@Data
public class WithdrawRequest {

    private Long accountId;

    private double amount;
}
