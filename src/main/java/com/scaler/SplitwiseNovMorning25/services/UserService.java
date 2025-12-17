package com.scaler.SplitwiseNovMorning25.services;

import com.scaler.SplitwiseNovMorning25.DTOs.Transaction;
import com.scaler.SplitwiseNovMorning25.models.*;
import com.scaler.SplitwiseNovMorning25.repositories.GroupRepositories;
import com.scaler.SplitwiseNovMorning25.strategies.SettleUpStrategy;
import com.scaler.SplitwiseNovMorning25.strategies.SettleUpStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    GroupRepositories groupRepositories;

    public List<Transaction> settleUpGroup(Long groupId){
        // Fetch the group
        Optional<Group> optionalGroup = groupRepositories.findById(groupId);
        // Check if group exists
        if(optionalGroup.isEmpty()){
            throw new RuntimeException("Group ID is invalid");
        }
        Group group = optionalGroup.get();
        // Fetch all expenses from the group
        List<Expense> expenseList = group.getExpenseList();

        // Go through all the ExpenseUsers of expenses and create the balanceMap
        Map<Long, Integer> balanceMap = new HashMap<>();

        for(Expense expense : expenseList){
            List<ExpenseUser> expenseUserList = expense.getExpenseUsers();
            for(ExpenseUser expenseUser : expenseUserList){
                Long userId = expenseUser.getUser().getId();
                balanceMap.putIfAbsent(userId, 0);

                if(expenseUser.getExpenseUserType().equals(ExpenseUserType.PAID)){
                    balanceMap.put(userId, balanceMap.get(userId) + expenseUser.getAmount());
                }else{
                    balanceMap.put(userId, balanceMap.get(userId) - expenseUser.getAmount());
                }
            }
        }

        // Use our settleup algo to get the transactions from the balance map
        SettleUpStrategy strategy = SettleUpStrategyFactory.getStrategy(SettleUpStrategyType.HEAP);
        List<Transaction> transactions = strategy.settleUp(balanceMap);

        return transactions;
    }
}
