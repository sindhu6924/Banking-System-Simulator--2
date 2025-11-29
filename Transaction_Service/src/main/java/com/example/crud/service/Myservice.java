package com.example.crud.service;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crud.dto.Account;
import com.example.crud.dto.BalanceUpdateDTO;
import com.example.crud.dto.NotificationRequest;
import com.example.crud.entity.Transaction;
import com.example.crud.feign.AccountClient;
import com.example.crud.feign.NotificationClient;
import com.example.crud.repository.Myrepo;

@Service
public class Myservice {
	
	@Autowired
	private Myrepo repo;
	
	@Autowired
	private AccountClient accountClient;
	
	private static final Logger logger = LoggerFactory.getLogger(Myservice.class);

	
	@Autowired
	private NotificationClient notificationClient;
	
	 

	
	public Transaction deposit(String accountNumber, Double amount) {
	    Transaction txn = new Transaction();
	    try {
	        // 1. Fetch account
	        Account acc=accountClient.getAccount(accountNumber);
	        if (acc == null) throw new RuntimeException("Account does not exist!");
	        logger.info("Account fetched: {}", acc);

	        // 2. Update balance
	        BalanceUpdateDTO bt = new BalanceUpdateDTO();
	        bt.setBalance(amount);
	        accountClient.updateBalance(accountNumber, bt);
	        logger.info("Balance updated successfully");

	        // 3. Prepare transaction
	        txn.setTransactionId("TXND-" + accountNumber.substring(0, Math.min(6, accountNumber.length())));
	        txn.setType("DEPOSIT");
	        txn.setAmount(amount);
	        txn.setTimestamp(new Date());
	        txn.setStatus("SUCCESS");
	        txn.setSourceAccount(accountNumber);
	        txn.setDestinationAccount(null); // explicitly

	        // 4. Save transaction
	        logger.info("Transaction ready to save: {}", txn);
	        Transaction savedTxn = repo.save(txn);
	       
	        String email = acc.getEmail();
	        NotificationRequest request = new NotificationRequest();
	        request.setToEmail(email);
	        request.setMessage("Deposit Successful: " + amount);
	        notificationClient.sendNotification(request);
	       
	      
	        

	        return savedTxn;

	    } catch (Exception e) {
	        logger.error("Deposit failed: ", e);
	        throw new RuntimeException("Deposit failed: " + e.getMessage());
	    }
	}



	public Transaction withdraw(String accountNumber, Double amount) {
	    Account acc = accountClient.getAccount(accountNumber);
	    if (acc == null) {
	        throw new RuntimeException("Account does not exist!");
	    }
	    if (acc.getBalance() < amount) {
	        throw new RuntimeException("Insufficient balance");
	    }

	    BalanceUpdateDTO bt = new BalanceUpdateDTO();
	    bt.setBalance(-amount);   
	    accountClient.updateBalance(accountNumber, bt);

	    Transaction txn = new Transaction();
	    txn.setTransactionId("TXNW-" + accountNumber.substring(0, 6));
	    txn.setType("WITHDRAW");
	    txn.setAmount(amount);
	    txn.setTimestamp(new Date());
	    txn.setStatus("SUCCESS");
	    txn.setSourceAccount(accountNumber);
	    
	    String email = acc.getEmail();
        NotificationRequest request = new NotificationRequest();
        request.setToEmail(email);
        request.setMessage("Withdraw Successful: " + amount);
        notificationClient.sendNotification(request);
	    

	    return repo.save(txn);
	}


	public Transaction transfer(String sourceAccount, String destinationAccount, Double amount) {
	    Account acc1 = accountClient.getAccount(sourceAccount);
	    Account acc2 = accountClient.getAccount(destinationAccount);

	    if (acc1 == null || acc2 == null) {
	        throw new RuntimeException("One or both accounts do not exist!");
	    }
	    if (acc1.getBalance() < amount) {
	        throw new RuntimeException("Insufficient balance in source account!");
	    }

	    BalanceUpdateDTO debit = new BalanceUpdateDTO();
	    debit.setBalance(-amount);
	    accountClient.updateBalance(sourceAccount, debit);

	    BalanceUpdateDTO credit = new BalanceUpdateDTO();
	    credit.setBalance(amount);
	    accountClient.updateBalance(destinationAccount, credit);

	    Transaction txn = new Transaction();
	    txn.setTransactionId("TXN-" + sourceAccount.substring(0, 2) + destinationAccount.substring(0, 2));
	    txn.setType("TRANSFER");
	    txn.setAmount(amount);
	    txn.setTimestamp(new Date());
	    txn.setStatus("SUCCESS");
	    txn.setSourceAccount(sourceAccount);
	    txn.setDestinationAccount(destinationAccount);
	    
	    String email = acc1.getEmail();
        NotificationRequest request = new NotificationRequest();
        request.setToEmail(email);
        request.setMessage("Withdraw Successful: " + amount);
        notificationClient.sendNotification(request);
        
        String email2 = acc2.getEmail();
        NotificationRequest request1 = new NotificationRequest();
        request1.setToEmail(email2);
        request1.setMessage("Deposit Successful: " + amount);
        notificationClient.sendNotification(request);

	    return repo.save(txn);
	}

		public List<Transaction> getTransactions(String accountNumber) {
			logger.info("Fetching transactions for account: {}", accountNumber);
			return repo.findBySourceAccount(accountNumber);
		}

	}
