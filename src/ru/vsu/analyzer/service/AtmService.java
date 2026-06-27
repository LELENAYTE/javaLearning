package ru.vsu.analyzer.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vsu.analyzer.model.*;
import ru.vsu.analyzer.repository.*;
import java.util.List;

@Service
public class AtmService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public AtmService(UserRepository userRepository, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public UserEntity register(String login, String password) {
        if (userRepository.findByLogin(login).isPresent()) throw new RuntimeException("User exists");
        return userRepository.save(new UserEntity(null, login, password));
    }

    public UserEntity login(String login, String password) {
        UserEntity user = userRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!user.getPassword().equals(password)) throw new RuntimeException("Wrong password");
        return user;
    }

    @Transactional
    public AccountEntity createAccount(Long userId, AccountType type) {
        return accountRepository.save(new AccountEntity(null, userId, type));
    }

    public List<AccountEntity> getAccounts(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    public AccountEntity getAccount(Long accountId) {
        return accountRepository.findById(accountId).orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    public AccountEntity deposit(Long accountId, long amount) {
        AccountEntity acc = getAccount(accountId);
        acc.setBalance(acc.getBalance() + amount);
        return accountRepository.save(acc);
    }

    @Transactional
    public AccountEntity withdraw(Long accountId, long amount) {
        AccountEntity acc = getAccount(accountId);
        if (acc.getAvailableBalance() < amount) throw new RuntimeException("No money");
        acc.setBalance(acc.getBalance() - amount);
        return accountRepository.save(acc);
    }

    @Transactional
    public void transfer(Long fromId, Long toId, long amount) {
        AccountEntity from = getAccount(fromId);
        AccountEntity to = getAccount(toId);
        if (from.getAvailableBalance() < amount) throw new RuntimeException("No money");
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);
    }
}
