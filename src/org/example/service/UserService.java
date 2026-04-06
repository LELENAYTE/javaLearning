package org.example.service;

import org.example.domain.User;
import org.example.exception.InvalidCredentialsException;
import org.example.exception.InvalidPasswordException;
import org.example.exception.UserAlreadyExistsException;
import org.example.exception.UserLoginNotFoundException;
import org.example.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signIn(String login, String password)
            throws UserLoginNotFoundException, InvalidPasswordException, InvalidCredentialsException {
        if (login == null || login.isBlank()) {
            throw new InvalidCredentialsException("Логин не может быть пустым.");
        }
        User user = userRepository
                .findByLogin(login.trim())
                .orElseThrow(() -> new UserLoginNotFoundException(login));

        if (password == null || !password.equals(user.getPassword())) {
            throw new InvalidPasswordException();
        }
        return user;
    }

    public User signUp(String login, String password)
            throws UserAlreadyExistsException, InvalidCredentialsException {
        if (login == null || login.isBlank()) {
            throw new InvalidCredentialsException("Логин не может быть пустым.");
        }
        String trimmed = login.trim();
        if (userRepository.existsByLogin(trimmed)) {
            throw new UserAlreadyExistsException(trimmed);
        }
        if (password == null || password.isEmpty()) {
            throw new InvalidCredentialsException("Пароль не может быть пустым.");
        }
        User user = new User(trimmed, password);
        userRepository.save(user);
        return user;
    }
}
