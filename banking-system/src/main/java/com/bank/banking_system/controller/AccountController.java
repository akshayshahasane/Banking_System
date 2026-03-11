package com.bank.banking_system.controller;

import com.bank.banking_system.dto.CreateAccountRequest;
import com.bank.banking_system.dto.DepositRequest;
import com.bank.banking_system.dto.TransferRequest;
import com.bank.banking_system.dto.WithdrawRequest;
import com.bank.banking_system.entity.Account;
import com.bank.banking_system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // CREATE ACCOUNT
    @PostMapping("/create")
    public Account createAccount(@RequestBody CreateAccountRequest request){
        return accountService.createAccount(request);
    }

    // DEPOSIT
    @PostMapping("/deposit")
    public Account deposit(@RequestBody DepositRequest request){
        return accountService.deposit(request);
    }

    // WITHDRAW
    @PostMapping("/withdraw")
    public Account withdraw(@RequestBody WithdrawRequest request){
        return accountService.withdraw(request);
    }

    // GET ACCOUNT
    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id){
        return accountService.getAccount(id);
    }

    // TRANSFER
    @PostMapping("/transfer")
    public String transferMoney(@RequestBody TransferRequest request){
        return accountService.transferMoney(request);
    }
}
