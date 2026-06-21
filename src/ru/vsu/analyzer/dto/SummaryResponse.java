package ru.vsu.analyzer.dto;

public class SummaryResponse {
    private final Long userId;
    private final long totalBalance;
    private final long totalAvailableBalance;
    private final int accountsCount;

    public SummaryResponse(Long userId, long totalBalance, long totalAvailableBalance, int accountsCount) {
        this.userId = userId;
        this.totalBalance = totalBalance;
        this.totalAvailableBalance = totalAvailableBalance;
        this.accountsCount = accountsCount;
    }

    public Long getUserId() { return userId; }
    public long getTotalBalance() { return totalBalance; }
    public long getTotalAvailableBalance() { return totalAvailableBalance; }
    public int getAccountsCount() { return accountsCount; }
}
