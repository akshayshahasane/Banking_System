package com.bank.banking_system.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {

    private String accountHolderName;

    private String accountType;

    private double initialBalance;
}
