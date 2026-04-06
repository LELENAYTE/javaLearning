package org.example.repository;

import org.example.domain.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private final Map<String, User> usersByLogin = new HashMap<>();

    public Optional<User> findByLogin(String login) {
        return Optional.ofNullable(usersByLogin.get(login));
    }

    public void save(User user) {
        usersByLogin.put(user.getLogin(), user);
    }

    public boolean existsByLogin(String login) {
        return usersByLogin.containsKey(login);
    }
}
