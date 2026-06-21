package ru.vsu.analyzer.repository;

import org.springframework.stereotype.Repository;
import ru.vsu.analyzer.model.AccountEntity;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class AccountRepository {
    private final Map<Long, AccountEntity> accounts = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public AccountEntity save(AccountEntity account) {
        if (account.getId() == null) {
            idGenerator.compareAndSet(0, 9); // Старт нумерации с 10 по ТЗ
            account = new AccountEntity(idGenerator.incrementAndGet(), account.getUserId(), account.getType());
        }
        accounts.put(account.getId(), account);
        return account;
    }

    public List<AccountEntity> findByUserId(Long userId) {
        return accounts.values().stream().filter(a -> a.getUserId().equals(userId)).collect(Collectors.toList());
    }

    public Optional<AccountEntity> findById(Long id) {
        return Optional.ofNullable(accounts.get(id));
    }
}
