package ru.vsu.analyzer.model;

public class AccountEntity {
    private Long id;
    private Long userId;
    private AccountType type;
    private long balance;
    private long creditLine;

    public AccountEntity(Long id, Long userId, AccountType type) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.balance = 0;
        this.creditLine = (type == AccountType.CREDIT) ? 20000 : 0;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public AccountType getType() { return type; }
    public long getBalance() { return balance; }
    public void setBalance(long balance) { this.balance = balance; }
    public long getCreditLine() { return creditLine; }

    public long getAvailableBalance() {
        return type == AccountType.CREDIT ? balance + creditLine : balance;
    }
}
