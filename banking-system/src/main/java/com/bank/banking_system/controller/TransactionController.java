package com.bank.banking_system.controller;

import com.bank.banking_system.entity.Transaction;
import com.bank.banking_system.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/history/{accountNumber}")
    public List<Transaction> getTransactionHistory(@PathVariable String accountNumber){

        return transactionService.getTransactionHistory(accountNumber);
    }
}
