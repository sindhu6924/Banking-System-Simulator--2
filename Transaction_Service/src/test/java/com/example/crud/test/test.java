package com.example.crud.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.crud.dto.Account;
import com.example.crud.dto.BalanceUpdateDTO;
import com.example.crud.dto.NotificationRequest;
import com.example.crud.entity.Transaction;
import com.example.crud.feign.AccountClient;
import com.example.crud.feign.NotificationClient;
import com.example.crud.repository.Myrepo;
import com.example.crud.service.Myservice;

public class test {

    @Mock
    private Myrepo repo;

    @Mock
    private AccountClient accountClient;

    @Mock
    private NotificationClient notificationClient;

    @InjectMocks
    private Myservice service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDeposit() {
        String accountNumber = "MAN5160";
        Double amount = 100.0;

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(500.0);

        when(accountClient.getAccount(accountNumber)).thenReturn(account);
        when(repo.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Transaction result = service.deposit(accountNumber, amount);

        assertEquals("DEPOSIT", result.getType());
        assertEquals(amount, result.getAmount());

        verify(accountClient, times(1))
            .updateBalance(eq(accountNumber), argThat(dto -> dto.getBalance().equals(amount)));

        verify(notificationClient, times(1)).sendNotification(any(NotificationRequest.class));
        verify(repo, times(1)).save(any(Transaction.class));
    }

    @Test
    void testWithdraw() {
        String accountNumber = "MAN5160";
        Double amount = 200.0;

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(500.0);

        when(accountClient.getAccount(accountNumber)).thenReturn(account);
        when(repo.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Transaction result = service.withdraw(accountNumber, amount);

        assertEquals("WITHDRAW", result.getType());
        assertEquals(amount, result.getAmount());

        verify(accountClient, times(1))
            .updateBalance(eq(accountNumber), argThat(dto -> dto.getBalance().equals(-amount)));

        verify(repo, times(1)).save(any(Transaction.class));
    }

    @Test
    void testTransfer() {
        String source = "MAN5160";
        String destination = "SIN9693";
        Double amount = 150.0;

        Account acc1 = new Account();
        acc1.setAccountNumber(source);
        acc1.setBalance(400.0);

        Account acc2 = new Account();
        acc2.setAccountNumber(destination);
        acc2.setBalance(200.0);

        when(accountClient.getAccount(source)).thenReturn(acc1);
        when(accountClient.getAccount(destination)).thenReturn(acc2);
        when(repo.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Transaction result = service.transfer(source, destination, amount);

        assertEquals("TRANSFER", result.getType());
        assertEquals(amount, result.getAmount());

        verify(accountClient, times(1))
            .updateBalance(eq(source), argThat(dto -> dto.getBalance().equals(-amount)));
        verify(accountClient, times(1))
            .updateBalance(eq(destination), argThat(dto -> dto.getBalance().equals(amount)));

        verify(repo, times(1)).save(any(Transaction.class));
    }
}
