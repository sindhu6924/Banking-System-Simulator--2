package com.example.crud.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferReques {
	 private String sourceAccount;
	 private String destinationAccount;
	 private Double amount;

}
