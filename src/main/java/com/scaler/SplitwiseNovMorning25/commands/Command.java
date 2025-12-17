package com.scaler.SplitwiseNovMorning25.commands;

public interface Command {
    void execute(String input);
    boolean matches(String input);
}
