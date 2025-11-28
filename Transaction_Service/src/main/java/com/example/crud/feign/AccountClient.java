package com.example.crud.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.crud.dto.Account;




@FeignClient(name = "account-service", url = "http://localhost:2222")
public interface AccountClient {
	
	@PutMapping("/api/accounts/{accountNumber}/balance")
	public String updateBalance(@PathVariable String accountNumber,@RequestBody Double amount);
	@GetMapping("/api/accounts/{accountNumber}")
	 public Account  getAccount(@PathVariable String accountNumber) ;
	
	
}


