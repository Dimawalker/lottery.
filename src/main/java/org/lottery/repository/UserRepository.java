package org.lottery.repository;

public interface UserRepository {
    // Найти пользователя по токену
    User findByToken(String token);
}