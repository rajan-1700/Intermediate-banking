package com.example.Accounts.service;

import com.example.Accounts.dto.AccountRequestDto;
import com.example.Accounts.dto.AccountResponseDto;

import java.util.List;

public interface AccountService {
    AccountResponseDto createAccount(AccountRequestDto dto);
    AccountResponseDto getAccountById(Long id);
    List<AccountResponseDto> getAllAccounts();
    AccountResponseDto updateAccount(Long id, AccountRequestDto dto);
    void deleteAccount(Long id);
}
