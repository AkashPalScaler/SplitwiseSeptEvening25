package com.scaler.SplitwiseNovMorning25.controllers;

import com.scaler.SplitwiseNovMorning25.DTOs.ResponseStatus;
import com.scaler.SplitwiseNovMorning25.DTOs.SettleUpGroupRequestDTO;
import com.scaler.SplitwiseNovMorning25.DTOs.SettleUpGroupResponseDTO;
import com.scaler.SplitwiseNovMorning25.DTOs.Transaction;
import com.scaler.SplitwiseNovMorning25.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

// ServiceRegistry { "UserService" -> UserServiceSingletonObject}
// ControllerRegistry { "UserController" -> UserControllerSingletonObject}


@Controller
public class UserController {
    @Autowired
    UserService userService;

    SettleUpGroupResponseDTO settleUpGroup(SettleUpGroupRequestDTO requestDTO){
        SettleUpGroupResponseDTO responseDTO = new SettleUpGroupResponseDTO();
        try{
            List<Transaction> transactions = userService.settleUpGroup(requestDTO.getGroupId());
        }catch(Exception e){
            responseDTO.setResponseStatus(ResponseStatus.FAILURE);
            responseDTO.setMessage("Failed to fetch the transactions to settle up the group");
        }
    }
}
