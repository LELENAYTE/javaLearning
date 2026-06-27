package ru.vsu.analyzer.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType type;

    private long balance;

    @Column(name = "credit_line")
    private long creditLine;

    public AccountEntity() {}

    public AccountEntity(Long id, Long userId, AccountType type) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.balance = 0;
        this.creditLine = (type == AccountType.CREDIT) ? 20000 : 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public AccountType getType() { return type; }
    public void setType(AccountType type) { this.type = type; }
    public long getBalance() { return balance; }
    public void setBalance(long balance) { this.balance = balance; }
    public long getCreditLine() { return creditLine; }
    public void setCreditLine(long creditLine) { this.creditLine = creditLine; }

    @Transient
    public long getAvailableBalance() {
        return type == AccountType.CREDIT ? balance + creditLine : balance;
    }
}
