package org.lottery.service;

import org.lottery.model.User;
import org.lottery.repository.UserRepository;

public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Проверка токена и получение пользователя
    public User authenticate(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        return userRepository.findByToken(token);
    }
}