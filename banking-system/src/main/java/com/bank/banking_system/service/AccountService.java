package com.bank.banking_system.service;

import com.bank.banking_system.dto.CreateAccountRequest;
import com.bank.banking_system.dto.DepositRequest;
import com.bank.banking_system.dto.TransferRequest;
import com.bank.banking_system.dto.WithdrawRequest;
import com.bank.banking_system.entity.Account;
import com.bank.banking_system.entity.Transaction;
import com.bank.banking_system.exception.ResourceNotFoundException;
import com.bank.banking_system.repository.AccountRepository;
import com.bank.banking_system.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // CREATE ACCOUNT
    public Account createAccount(CreateAccountRequest request) {

        Account account = new Account();

        account.setAccountHolderName(request.getAccountHolderName());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getInitialBalance());
        account.setStatus("ACTIVE");

        // generate random account number
        account.setAccountNumber(UUID.randomUUID().toString());

        return accountRepository.save(account);
    }

    // DEPOSIT
    public Account deposit(DepositRequest request) {

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        account.setBalance(account.getBalance() + request.getAmount());

        return accountRepository.save(account);
    }

    // WITHDRAW
    public Account withdraw(WithdrawRequest request) {

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if(account.getBalance() < request.getAmount()){
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - request.getAmount());

        return accountRepository.save(account);
    }

    // GET ACCOUNT
    public Account getAccount(Long id){

        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // TRANSFER MONEY
    @Transactional
    public String transferMoney(TransferRequest request){

        Account sender = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if(sender.getBalance() < request.getAmount()){
            throw new RuntimeException("Insufficient balance");
        }

        // deduct money from sender
        sender.setBalance(sender.getBalance() - request.getAmount());

        // add money to receiver
        receiver.setBalance(receiver.getBalance() + request.getAmount());

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // save transaction record
        Transaction transaction = new Transaction();

        transaction.setFromAccount(sender.getAccountNumber());
        transaction.setToAccount(receiver.getAccountNumber());
        transaction.setAccountNumber(sender.getAccountNumber());
        transaction.setAmount(request.getAmount());
        transaction.setType("TRANSFER");
        transaction.setDate(LocalDateTime.now());

        transactionRepository.save(transaction);

        return "Money transferred successfully";
    }


}
