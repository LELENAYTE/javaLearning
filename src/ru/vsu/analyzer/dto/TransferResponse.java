package ru.vsu.analyzer.dto;

public class TransferResponse {
    private final Long fromAccountId;
    private final Long toAccountId;
    private final long amount;
    private final String status;

    public TransferResponse(Long fromAccountId, Long toAccountId, long amount, String status) {
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.status = status;
    }

    public Long getFromAccountId() { return fromAccountId; }
    public Long getToAccountId() { return toAccountId; }
    public long getAmount() { return amount; }
    public String getStatus() { return status; }
}
