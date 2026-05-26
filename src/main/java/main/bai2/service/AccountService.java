package main.bai2.service;

import com.example.payment.dto.CreateAccountRequest;
import com.example.payment.entity.UserAccount;

public interface AccountService {
    UserAccount createAccount(CreateAccountRequest request);
}