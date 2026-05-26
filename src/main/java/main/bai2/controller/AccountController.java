package main.bai2.controller;

import com.example.payment.dto.CreateAccountRequest;
import com.example.payment.entity.UserAccount;
import com.example.payment.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public UserAccount create(
            @Valid @RequestBody CreateAccountRequest request
    ) {

        return accountService.createAccount(request);
    }
}
