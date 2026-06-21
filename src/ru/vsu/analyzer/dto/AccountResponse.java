package ru.vsu.analyzer.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import ru.vsu.analyzer.model.AccountEntity;
import ru.vsu.analyzer.model.AccountType;

@JsonInclude(JsonInclude.Include.NON_DEFAULT)
public class AccountResponse {
    private final Long id;
    private final AccountType type;
    private final long balance;
    private final long creditLine;
    private final long availableBalance;

    public AccountResponse(AccountEntity entity) {
        this.id = entity.getId();
        this.type = entity.getType();
        this.balance = entity.getBalance();
        this.creditLine = entity.getCreditLine();
        this.availableBalance = entity.getAvailableBalance();
    }

    public Long getId() { return id; }
    public AccountType getType() { return type; }
    public long getBalance() { return balance; }
    public long getCreditLine() { return creditLine; }
    public long getAvailableBalance() { return availableBalance; }
}
