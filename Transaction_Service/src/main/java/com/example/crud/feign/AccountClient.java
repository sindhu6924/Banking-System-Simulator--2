package com.example.crud.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.crud.dto.BalanceUpdateDTO;
import com.example.crud.dto.Account;



@FeignClient(name = "account-service", url = "http://localhost:8081/api/accounts")
public interface AccountClient {
	
	@PutMapping("/{accountNumber}/balance")
	public void updateBalance(@PathVariable("accountNumber") String accountNumber,@RequestBody BalanceUpdateDTO account);
	@GetMapping("/{accountNumber}")
	 public Account  getAccount(@PathVariable("accountNumber") String accountNumber) ;
	
	
}


