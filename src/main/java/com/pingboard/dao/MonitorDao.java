package com.pingboard.dao;

import com.pingboard.model.Monitor;
import com.pingboard.util.Db;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonitorDao {

    public long create(long userId, String name, String url, int intervalSec, int timeoutMs, int expectedStatus) {
        String sql = "INSERT INTO monitors (user_id, name, url, check_interval_sec, timeout_ms, expected_status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, userId);
            ps.setString(2, name);
            ps.setString(3, url);
            ps.setInt(4, intervalSec);
            ps.setInt(5, timeoutMs);
            ps.setInt(6, expectedStatus);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getLong(1);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not create monitor", e);
        }
    }

    public List<Monitor> findByUser(long userId) {
        String sql = "SELECT id, user_id, name, url, check_interval_sec, timeout_ms, expected_status, "
                + "is_active, current_status, created_at FROM monitors WHERE user_id = ? ORDER BY id";
        List<Monitor> out = new ArrayList<>();
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new Monitor(
                            rs.getLong("id"), rs.getLong("user_id"),
                            rs.getString("name"), rs.getString("url"),
                            rs.getInt("check_interval_sec"), rs.getInt("timeout_ms"),
                            rs.getInt("expected_status"), rs.getBoolean("is_active"),
                            rs.getString("current_status"),
                            rs.getTimestamp("created_at").toLocalDateTime()));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not list monitors", e);
        }
        return out;
    }

    public boolean setActive(long monitorId, long userId, boolean active) {
        String sql = "UPDATE monitors SET is_active = ? WHERE id = ? AND user_id = ?";
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setLong(2, monitorId);
            ps.setLong(3, userId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("Could not update monitor", e);
        }
    }

    public boolean delete(long monitorId, long userId) {
        String sql = "DELETE FROM monitors WHERE id = ? AND user_id = ?";
        try (Connection c = Db.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, monitorId);
            ps.setLong(2, userId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("Could not delete monitor", e);
        }
    }
}