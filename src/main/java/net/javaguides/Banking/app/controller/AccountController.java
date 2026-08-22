package net.javaguides.Banking.app.controller;

import net.javaguides.Banking.app.dto.AccountDto;
import net.javaguides.Banking.app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
// Added account validation enhancement
@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    private AccountService accountService;

    //add account REST API
    @PostMapping
    public ResponseEntity<AccountDto> gaddAccount(@RequestBody AccountDto accountDto) {
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);

    }

    // GET account REST API
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id) {
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
        //@PathVariable → gets value from URL
    }

    //@RequestBody is used to receive data from the client in JSON format.
// DEPOSIT REST API PUT API
    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        Double amount = request.get("amount");
        AccountDto accountDto = accountService.deposit(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // Withdraw API
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable long id, @RequestBody Map<String, Double> request) {
        double amount = request.get("amount");
        AccountDto accountDto = accountService.withdraw(id, amount);
        return ResponseEntity.ok(accountDto);
    }
}
    //GET ALL ACCOUNTS REST API
//    public ResponseEntity<AccountDto> getAllAccounts(){
//        List<AccountDto> account
//    }
