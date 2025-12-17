package com.scaler.SplitwiseNovMorning25.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "user_splitwise")
public class User extends BaseModel {
    private String name;
    private String email;
    private String password;
}
