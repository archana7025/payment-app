package com.bank.paymentservice.service;

import com.bank.paymentcommon.dto.LoginRequest;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    public boolean checkLogin(LoginRequest request) {
        // Very simple dummy check
        return "user".equals(request.getUsername()) && 
               "1234".equals(request.getPassword());
    }
}