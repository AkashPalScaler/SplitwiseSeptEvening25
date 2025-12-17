package com.scaler.SplitwiseNovMorning25.strategies;

import com.scaler.SplitwiseNovMorning25.DTOs.Transaction;

import java.util.List;
import java.util.Map;

public interface SettleUpStrategy {
    List<Transaction> settleUp(Map<Long, Integer> balanceMap);
}
