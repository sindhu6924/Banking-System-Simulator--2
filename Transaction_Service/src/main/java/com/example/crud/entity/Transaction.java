package com.example.crud.entity;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document(collection = "transactions")
public class Transaction {
	@Id
    private String id; // MongoDB ObjectId
    private String transactionId; 
    private String type; // DEPOSIT, WITHDRAW, TRANSFER
    private Double amount;
    private Date timestamp;
    private String status; // SUCCESS, FAILED
    private String sourceAccount;
    private String destinationAccount;

}
