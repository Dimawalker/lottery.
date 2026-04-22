package org.lottery.repository;

import org.lottery.config.DatabaseConfig;
import org.lottery.model.User;

import java.sql.*;

public class UserRepositoryImpl implements UserRepository {

    private final DatabaseConfig dbConfig;

    public UserRepositoryImpl(DatabaseConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    @Override
    public User findByToken(String token) {
        String sql = "SELECT id, username, email, role, token FROM users WHERE token = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, token);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setToken(rs.getString("token"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}