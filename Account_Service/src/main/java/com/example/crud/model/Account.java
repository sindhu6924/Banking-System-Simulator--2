package com.example.crud.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@Document(collection = "accounts")
public class Account {
	 @Id
	    private String id; // MongoDB ObjectId
	    
	    private String accountNumber; // Custom account number
	    private String holderName;
	    private Double balance;
	    private String status; 

}
