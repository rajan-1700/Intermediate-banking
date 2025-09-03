package com.example.Accounts.service;

import com.example.Accounts.dto.*;
import com.example.Accounts.entity.Account;
import com.example.Accounts.exception.ResourceNotFoundException;
import com.example.Accounts.mapper.AccountMapper;
import com.example.Accounts.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponseDto createAccount(AccountRequestDto dto) {
        Account account = AccountMapper.toEntity(dto);
        return AccountMapper.toDto(accountRepository.save(account));
    }

    @Override
    public AccountResponseDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));
        return AccountMapper.toDto(account);
    }

    @Override
    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(AccountMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDto updateAccount(Long id, AccountRequestDto dto) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));

        account.setAccountHolderName(dto.getAccountHolderName());
        account.setAccountNumber(dto.getAccountNumber());
        account.setBalance(dto.getBalance());

        return AccountMapper.toDto(accountRepository.save(account));
    }

    @Override
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new ResourceNotFoundException("Account not found with id " + id);
        }
        accountRepository.deleteById(id);
    }
}
