package com.scaler.SplitwiseNovMorning25.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Transaction {
    Long giverUserId;
    Long receiverUserId;
    Integer amount;
}
