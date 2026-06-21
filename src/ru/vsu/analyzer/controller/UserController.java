package ru.vsu.analyzer.controller;

import org.springframework.web.bind.annotation.*;
import ru.vsu.analyzer.dto.*;
import ru.vsu.analyzer.model.*;
import ru.vsu.analyzer.service.AtmService;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {
    private final AtmService service;
    public UserController(AtmService service) { this.service = service; }

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRequest req) {
        UserEntity user = service.register(req.login, req.password);
        return new UserResponse(user.getId(), user.getLogin());
    }

    @PostMapping("/{userId}/accounts")
    public AccountResponse createAccount(@PathVariable Long userId, @RequestBody AccountRequest req) {
        return new AccountResponse(service.createAccount(userId, req.type));
    }

    @GetMapping("/{userId}/accounts")
    public List<AccountResponse> getAccounts(@PathVariable Long userId) {
        return service.getAccounts(userId).stream().map(AccountResponse::new).collect(Collectors.toList());
    }

    @GetMapping("/{userId}/accounts/summary")
    public SummaryResponse getAccountsSummary(@PathVariable Long userId) {
        List<AccountEntity> accounts = service.getAccounts(userId);
        long totalBalance = accounts.stream().mapToLong(AccountEntity::getBalance).sum();
        long totalAvailable = accounts.stream().mapToLong(AccountEntity::getAvailableBalance).sum();
        return new SummaryResponse(userId, totalBalance, totalAvailable, accounts.size());
    }
}
