package ru.vsu.analyzer.controller;

import org.springframework.web.bind.annotation.*;
import ru.vsu.analyzer.dto.*;
import ru.vsu.analyzer.service.AtmService;

@RestController
@RequestMapping
public class AccountController {
    private final AtmService service;
    public AccountController(AtmService service) { this.service = service; }

    @GetMapping("/accounts/{accountId}")
    public AccountResponse getAccount(@PathVariable Long accountId) {
        return new AccountResponse(service.getAccount(accountId));
    }

    @PostMapping("/accounts/{accountId}/deposit")
    public AccountResponse deposit(@PathVariable Long accountId, @RequestBody AmountRequest req) {
        return new AccountResponse(service.deposit(accountId, req.amount));
    }

    @PostMapping("/accounts/{accountId}/withdraw")
    public AccountResponse withdraw(@PathVariable Long accountId, @RequestBody AmountRequest req) {
        return new AccountResponse(service.withdraw(accountId, req.amount));
    }

    @PostMapping("/transfers")
    public TransferResponse transfer(@RequestBody TransferRequest req) {
        service.transfer(req.fromAccountId, req.toAccountId, req.amount);
        return new TransferResponse(req.fromAccountId, req.toAccountId, req.amount, "SUCCESS");
    }
}
