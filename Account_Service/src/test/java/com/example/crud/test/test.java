package com.example.crud.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.crud.Exception.AccountNotFound;
import com.example.crud.Exception.CheckTheData;
import com.example.crud.Exception.InsufficientBalance;
import com.example.crud.model.Account;
import com.example.crud.repository.Myrepo;
import com.example.crud.service.Myservice;

public class test {
	@Mock
    private Myrepo repo;

    @InjectMocks
    private Myservice service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ---------- Test createAccount ----------
    @Test
    void testCreateAccount_Valid() {
        Account account = new Account();
        account.setHolderName("Manu");

        when(repo.save(any(Account.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Account result = service.createAccount(account);

        assertNotNull(result.getAccountNumber());
        assertEquals(0.0, result.getBalance());
        assertEquals("ACTIVE", result.getStatus());
        verify(repo, times(1)).save(any(Account.class));
    }

    @Test
    void testCreateAccount_EmptyName_ThrowsException() {
        Account account = new Account();
        account.setHolderName("");

        assertThrows(CheckTheData.class, () -> service.createAccount(account));
    }

    // ---------- Test getAccount ----------
    @Test
    void testGetAccount_Valid() {
        String accNo = "MAN1234";
        Account account = new Account();
        account.setAccountNumber(accNo);

        when(repo.findByAccountNumber(accNo)).thenReturn(Optional.of(account));

        Account result = service.getAccount(accNo);

        assertEquals(accNo, result.getAccountNumber());
        verify(repo, times(1)).findByAccountNumber(accNo);
    }

    @Test
    void testGetAccount_NotFound() {
        when(repo.findByAccountNumber("XYZ")).thenReturn(Optional.empty());
        assertThrows(AccountNotFound.class, () -> service.getAccount("XYZ"));
    }

    // ---------- Test updateBalance ----------
    @Test
    void testUpdateBalance_Deposit() {
        String accNo = "MAN1234";
        Account account = new Account();
        account.setAccountNumber(accNo);
        account.setBalance(200.0);

        when(repo.findByAccountNumber(accNo)).thenReturn(Optional.of(account));
        when(repo.save(any(Account.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Account result = service.updateBalance(accNo, 100.0);

        assertEquals(300.0, result.getBalance());
        verify(repo, times(1)).save(account);
    }

    @Test
    void testUpdateBalance_Insufficient_ThrowsException() {
        String accNo = "MAN1234";
        Account account = new Account();
        account.setAccountNumber(accNo);
        account.setBalance(50.0);

        when(repo.findByAccountNumber(accNo)).thenReturn(Optional.of(account));

        assertThrows(InsufficientBalance.class, () -> service.updateBalance(accNo, -100.0));
    }

    // ---------- Test updateStatus ----------
    @Test
    void testUpdateStatus_Valid() {
        String accNo = "MAN1234";
        Account account = new Account();
        account.setAccountNumber(accNo);
        account.setStatus("ACTIVE");

        when(repo.findByAccountNumber(accNo)).thenReturn(Optional.of(account));
        when(repo.save(any(Account.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Account result = service.updateStatus(accNo, "INACTIVE");

        assertEquals("INACTIVE", result.getStatus());
        verify(repo).save(account);
    }

    @Test
    void testUpdateStatus_Invalid_ThrowsException() {
        String accNo = "MAN1234";
        Account account = new Account();
        account.setAccountNumber(accNo);

        when(repo.findByAccountNumber(accNo)).thenReturn(Optional.of(account));

        assertThrows(CheckTheData.class, () -> service.updateStatus(accNo, "BLOCK"));
    }

}
