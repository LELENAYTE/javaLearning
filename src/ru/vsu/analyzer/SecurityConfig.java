package ru.vsu.analyzer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Хешируем пароли с солью
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Отключаем CSRF, так как у нас REST API
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/register").permitAll() // Регистрация доступна всем
                        .anyRequest().authenticated()                  // Все остальные эндпоинты защищены
                )
                .httpBasic(Customizer.withDefaults()); // Включаем HTTP Basic аутентификацию

        return http.build();
    }
}
