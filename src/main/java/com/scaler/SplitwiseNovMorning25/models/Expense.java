package com.scaler.SplitwiseNovMorning25.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Expense extends BaseModel{
    private String description;
    private Integer amount;

    @ManyToOne
    private User createdBy;

    // Expense 1:M expenseUser
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "expense")
    List<ExpenseUser> expenseUsers;
    // Expense M:1 Group
    @ManyToOne
    private Group group;
    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;

}
