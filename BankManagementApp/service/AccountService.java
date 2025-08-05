package com.example.BankManagementApp.service;

import com.example.BankManagementApp.entity.Account;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);

     Account getAccountDetailsByAccountNumber(Long accountNumber);

    List<Account> getAllAccountDetails();

    Account depositAmount(Long accountNumber, Double amount);

    Account withdrawAmount(Long accountNumber, Double amount);

    void closeAccount(Long accountNumber);
}
