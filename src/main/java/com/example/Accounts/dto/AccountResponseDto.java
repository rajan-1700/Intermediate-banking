

package com.example.Accounts.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountResponseDto {
    private Long id;
    private String accountHolderName;
    private String accountNumber;
    private Double balance;




}

