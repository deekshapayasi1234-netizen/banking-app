package net.javaguides.Banking.app.service;

import net.javaguides.Banking.app.dto.AccountDto;

import java.util.List;


public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, double amount);

    AccountDto withdraw(Long id, double amount);

    List<AccountDto> getAllaccounts();
}
//The Service Layer is used to contain the business logic of your application.
//It acts as a middle layer between:
//Controller
//Repository
//
//Architecture:
//Controller → Service → Repository → Database
//Simple analogy
//Controller
//
//Receptionist
//Takes request from user.
//
//Service
//
//Manager
//Applies business rules.
//
//Repository
//
//Worker
//Talks to database.