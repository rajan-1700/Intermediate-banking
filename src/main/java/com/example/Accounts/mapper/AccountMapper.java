package com.example.Accounts.mapper;

import com.example.Accounts.dto.*;
import com.example.Accounts.entity.Account;

public class AccountMapper {

    public static AccountResponseDto toDto(Account account) {
        return new AccountResponseDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getAccountNumber(),
                account.getBalance()
        );
    }

    public static Account toEntity(AccountRequestDto dto) {
        return Account.builder()
                .accountHolderName(dto.getAccountHolderName())
                .accountNumber(dto.getAccountNumber())
                .balance(dto.getBalance())
                .build();
    }
}
