package com.scaler.SplitwiseNovMorning25.DTOs;


import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class SettleUpGroupResponseDTO {
    List<Transaction> transactions;
    String message;
    ResponseStatus responseStatus;
}
