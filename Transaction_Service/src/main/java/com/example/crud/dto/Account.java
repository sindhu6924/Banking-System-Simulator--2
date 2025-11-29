package com.example.crud.dto;

import org.springframework.stereotype.Service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Account {
	private String accountNumber;
    private String holderName;
    private Double balance;
    private String status;
    private String email;

}
