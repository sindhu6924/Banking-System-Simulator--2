package com.example.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.dto.DepositRequest;
import com.example.crud.dto.TransferReques;
import com.example.crud.dto.WithdrawRequest;
import com.example.crud.entity.Transaction;
import com.example.crud.service.Myservice;



@RestController
public class MyControl {
	@Autowired
	private Myservice service;
	
	 @PostMapping("/deposit")
	    public ResponseEntity<Transaction> deposit(
	            @RequestBody DepositRequest request) {
	        return ResponseEntity.ok(service.deposit(request.getAccountNumber(), request.getAmount()));
	    }
	 
	 @PostMapping("/withdraw")
	    public ResponseEntity<Transaction> withdraw(
	            @RequestBody WithdrawRequest request) {

	        return ResponseEntity.ok(service.withdraw(request.getAccountNumber(), request.getAmount()));
	    }
	 
	 @PostMapping("/transfer")
	    public ResponseEntity<Transaction> transfer(
	            @RequestBody TransferReques request) {

	        return ResponseEntity.ok(service.transfer(request.getSourceAccount(), request.getDestinationAccount(), request.getAmount()));
	    }
	 
	 @GetMapping("/account/{accountNumber}")
	    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountNumber) {
	        return ResponseEntity.ok(service.getTransactions(accountNumber));
	    }
	

}
