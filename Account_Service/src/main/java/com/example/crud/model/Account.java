package com.example.crud.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "accounts")
public class Account {
	 @Id
	    private String id; // MongoDB ObjectId
	    
	    private String accountNumber; 
	    private String holderName;
	    private Double balance;
	    private String status; 
	    private String email; 

}
