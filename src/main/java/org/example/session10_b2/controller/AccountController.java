package org.example.session10_b2.controller;

import org.example.session10_b2.model.dto.CreateAccountRequest;
import org.example.session10_b2.model.entity.UserAccount;
import org.example.session10_b2.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/cart-items")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping
    public UserAccount createAccount( @RequestBody CreateAccountRequest createAccountRequest) {
        return accountService.createAccount(createAccountRequest);
    }
}
