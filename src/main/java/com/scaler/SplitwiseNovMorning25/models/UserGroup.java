package com.scaler.SplitwiseNovMorning25.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class UserGroup extends BaseModel{
    // UserGroup M:1 User
    @ManyToOne
    private User user;
    @ManyToOne
    private Group group;
}
