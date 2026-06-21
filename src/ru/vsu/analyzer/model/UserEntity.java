package ru.vsu.analyzer.model;

public class UserEntity {
    private Long id;
    private String login;
    private String password;

    public UserEntity(Long id, String login, String password) {
        this.id = id;
        this.login = login;
        this.password = password;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLogin() { return login; }
    public String getPassword() { return password; }
}
