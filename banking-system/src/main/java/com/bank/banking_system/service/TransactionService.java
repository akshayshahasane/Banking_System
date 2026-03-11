package com.bank.banking_system.service;

import com.bank.banking_system.entity.Transaction;
import com.bank.banking_system.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getTransactionHistory(String accountNumber){

        return transactionRepository.findByAccountNumber(accountNumber);
    }
}
