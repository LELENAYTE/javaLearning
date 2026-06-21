package ru.vsu.analyzer.dto;

public class AuthResponse {
    private final Long userId;
    private final String login;

    public AuthResponse(Long userId, String login) {
        this.userId = userId;
        this.login = login;
    }
    public Long getUserId() { return userId; }
    public String getLogin() { return login; }
}
