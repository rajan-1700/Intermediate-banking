

package com.example.Accounts.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountRequestDto {
    private String accountHolderName;
    private String accountNumber;
    private Double balance;
}