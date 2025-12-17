package com.scaler.SplitwiseNovMorning25.repositories;

import com.scaler.SplitwiseNovMorning25.models.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepositories extends JpaRepository<Expense, Long> {
}
