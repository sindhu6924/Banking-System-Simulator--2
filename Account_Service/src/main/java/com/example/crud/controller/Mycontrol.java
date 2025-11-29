package com.example.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.dto.BalanceUpdateDTO;
import com.example.crud.model.Account;
import com.example.crud.service.Myservice;

@RestController
@RequestMapping("/api/accounts")
public class Mycontrol {
	@Autowired
    private Myservice service;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        return ResponseEntity.ok(service.createAccount(account));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(service.getAccount(accountNumber));
    }

    @PutMapping("/{accountNumber}/balance")
    public ResponseEntity<Account> updateBalance(@PathVariable String accountNumber,
                                                 @RequestBody BalanceUpdateDTO  account) {
        return ResponseEntity.ok(service.updateBalance(accountNumber, account.getBalance()));
    }

    @PutMapping("/{accountNumber}/status")
    public ResponseEntity<Account> updateStatus(@PathVariable String accountNumber,
                                                @RequestBody String status) {
        return ResponseEntity.ok(service.updateStatus(accountNumber, status));
    }

}
