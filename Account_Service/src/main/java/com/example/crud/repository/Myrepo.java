package com.example.crud.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.crud.model.Account;

public interface Myrepo extends MongoRepository<Account, String>{
	Optional<Account> findByAccountNumber(String accountNumber);
}
