package com.pingboard.dao;

import com.pingboard.model.User;
import com.pingboard.util.Db;
import java.sql.*;
import java.util.Optional;

public class UserDao {

    public long create(String email, String passwordHash, String name) {
        String sql = "INSERT INTO users (email, password_hash, name) VALUES (?, ?, ?)";
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, email);
            ps.setString(2, passwordHash);
            ps.setString(3, name);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getLong(1);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not create user", e);
        }
    }

    public Optional<User> findByEmail(String email) {
        String sql = "SELECT id, email, password_hash, name, created_at FROM users WHERE email = ?";
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next())
                    return Optional.empty();
                return Optional.of(new User(
                        rs.getLong("id"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("name"),
                        rs.getTimestamp("created_at").toLocalDateTime()));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not find user", e);
        }
    }
}