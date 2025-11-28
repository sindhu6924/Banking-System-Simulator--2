package com.example.crud.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.crud.entity.Transaction;

public interface Myrepo extends MongoRepository<Transaction, String>{
	List<Transaction> findBySourceAccount(String accountNumber);
	 
}
