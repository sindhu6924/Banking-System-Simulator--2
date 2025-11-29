package com.example.crud.service;



import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crud.Exception.AccountNotFound;
import com.example.crud.Exception.CheckTheData;
import com.example.crud.Exception.InsufficientBalance;
import com.example.crud.model.Account;
import com.example.crud.repository.Myrepo;



@Service
public class Myservice {
	
	@Autowired
	private Myrepo repo;
	
	private static final Logger logger=org.slf4j.LoggerFactory.getLogger(Myservice.class);

	
	public Account createAccount(Account account) {
		logger.info("Creating new account for: {}",account.getHolderName());
        if (account.getHolderName() == null || account.getHolderName().trim().isEmpty()) {
        	 logger.error("Holder name is empty!");
        	throw new CheckTheData("Holder name cannot be empty!");
        }

        String initials = account.getHolderName().trim().substring(0, Math.min(3, account.getHolderName().length())).toUpperCase();
        int randomDigits = (int) (Math.random() * 9000) + 1000;
        account.setAccountNumber(initials + randomDigits);
        account.setBalance(0.0);
        account.setStatus("ACTIVE");
        logger.info("Account created successfully with number: {}", account.getAccountNumber());
        return repo.save(account);
    }

    public Account getAccount(String accountNumber) {
    	logger.info("Fetching account details for: {}", accountNumber);
        return repo.findByAccountNumber(accountNumber).orElseThrow(() -> {
			logger.error("Account not found: {}", accountNumber);
			return new AccountNotFound("Account not found");
		});        
    }

    public Account updateBalance(String accountNumber, Double amount) {
    	logger.info("Updating balance for account: {} by amount: {}", accountNumber, amount);
    	Account account = getAccount(accountNumber);
        Double updatedBalance = account.getBalance() + amount;
        if (updatedBalance < 0) {
        	logger.error("Insufficient balance for account: {}", accountNumber);
        	throw new InsufficientBalance("Balance cannot be negative");
        }
        
        account.setBalance(updatedBalance);
        logger.info("Balance updated successfully: {}", updatedBalance);
        return repo.save(account);
    }

    public Account updateStatus(String accountNumber, String status) {
    	 logger.info("Updating status for {} to {}", accountNumber, status);
    	Account account = getAccount(accountNumber);
        if (!status.equalsIgnoreCase("ACTIVE") && !status.equalsIgnoreCase("INACTIVE")) {
        	logger.error("Invalid status value: {}", status);
            throw new CheckTheData("Invalid status: Use ACTIVE or INACTIVE");
        }
        account.setStatus(status.toUpperCase());
        logger.info("Status updated successfully to {}", status);
        return repo.save(account);
    }

}
