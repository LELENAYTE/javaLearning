package ru.vsu.analyzer.repository;

import org.springframework.stereotype.Repository;
import ru.vsu.analyzer.model.UserEntity;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {
    private final Map<Long, UserEntity> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public UserEntity save(UserEntity user) {
        if (user.getId() == null) {
            user.setId(idGenerator.incrementAndGet());
        }
        users.put(user.getId(), user);
        return user;
    }

    public Optional<UserEntity> findByLogin(String login) {
        return users.values().stream().filter(u -> u.getLogin().equals(login)).findFirst();
    }
}
