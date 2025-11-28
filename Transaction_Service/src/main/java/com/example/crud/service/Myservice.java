package com.example.crud.service;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crud.dto.Account;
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
			logger.info("Deposit initiated for account: {} with amount: {}", accountNumber, amount);
			Account acc = accountClient.getAccount(accountNumber);
			if (acc == null) {
				logger.error("Deposit failed! Account {} does not exist", accountNumber);
				throw new RuntimeException("Account does not exist!");
			}
			accountClient.updateBalance(accountNumber, amount);
			Transaction txn = new Transaction();
			txn.setTransactionId("TXND-" + accountNumber.substring(0, 6));
			txn.setType("DEPOSIT");
			txn.setAmount(amount);
			txn.setTimestamp(new Date());
			txn.setStatus("SUCCESS");
			txn.setSourceAccount(accountNumber);
			logger.info("Deposit successful. Transaction ID: {}", txn.getTransactionId());
			NotificationRequest request = new NotificationRequest();
			request.setToEmail("user@gmail.com");
			request.setMessage("Deposit Successful: " + amount);
			notificationClient.sendNotification(request);
			return repo.save(txn);
		}

		public Transaction withdraw(String accountNumber, Double amount) {
			logger.info("Withdraw initiated for account: {} with amount: {}", accountNumber, amount);
			Account acc = accountClient.getAccount(accountNumber);
			if (acc == null) {
				logger.error("Withdraw failed! Account {} does not exist", accountNumber);
				throw new RuntimeException("Account does not exist!");
			}
			if (acc.getBalance() < amount) {
				logger.error("Insufficient balance for account: {}", accountNumber);
				throw new RuntimeException("Insufficient balance");
			}
			accountClient.updateBalance(accountNumber, -amount);
			Transaction txn = new Transaction();
			txn.setTransactionId("TXNW-" + accountNumber.substring(0, 6));
			txn.setType("WITHDRAW");
			txn.setAmount(amount);
			txn.setTimestamp(new Date());
			txn.setStatus("SUCCESS");
			txn.setSourceAccount(accountNumber);
			logger.info("Withdraw completed. Transaction ID: {}", txn.getTransactionId());
			return repo.save(txn);
		}

		public Transaction transfer(String sourceAccount, String destinationAccount, Double amount) {
			logger.info("Transfer initiated: {} -> {} of amount: {}", sourceAccount, destinationAccount, amount);
			Account acc1 = accountClient.getAccount(sourceAccount);
			Account acc2 = accountClient.getAccount(destinationAccount);
			if (acc1 == null || acc2 == null) {
				logger.error("Transfer failed! Accounts invalid: {} or {}", sourceAccount, destinationAccount);
				throw new RuntimeException("Account does not exist!");
			}
			if (acc1.getBalance() < amount) {
				logger.error("Transfer failed! Insufficient balance in account: {}", sourceAccount);
				throw new RuntimeException("Insufficient balance");
			}
			accountClient.updateBalance(sourceAccount, -amount);
			accountClient.updateBalance(destinationAccount, amount);
			Transaction txn = new Transaction();
			txn.setTransactionId("TXN-" + sourceAccount.substring(0, 2) + destinationAccount.substring(0, 2));
			txn.setType("TRANSFER");
			txn.setAmount(amount);
			txn.setTimestamp(new Date());
			txn.setStatus("SUCCESS");
			txn.setSourceAccount(sourceAccount);
			txn.setDestinationAccount(destinationAccount);
			logger.info("Transfer completed successfully. Transaction ID: {}", txn.getTransactionId());
			return repo.save(txn);
		}

		public List<Transaction> getTransactions(String accountNumber) {
			logger.info("Fetching transactions for account: {}", accountNumber);
			return repo.findBySourceAccount(accountNumber);
		}

	}
