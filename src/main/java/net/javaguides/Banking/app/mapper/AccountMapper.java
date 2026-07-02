package net.javaguides.Banking.app.mapper;

import net.javaguides.Banking.app.dto.AccountDto;
import net.javaguides.Banking.app.entity.Account;

public class AccountMapper {
    public static Account mapToAccount(AccountDto accountDto){
        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()

        );
        return account;
    }
    public static AccountDto mapToAccountDto(Account account){
        AccountDto accountDto= new AccountDto(
           account.getId(),
           account.getAccountHolderName(),
           account.getBalance()

        );
        return accountDto;

    }

}
//Why Mapper is used?
//Mapper converts:
//
//DTO → Entity
//Entity → DTO
//
//Example:
//
//AccountDto  → Account
//
//This helps avoid exposing entity directly in APIs.
//
//Very common in Spring Boot projects.