package com.pingboard.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public final class Db {
    private static final HikariDataSource DS;

    static {
        HikariConfig cfg = new HikariConfig();
        cfg.setJdbcUrl(env("DB_URL", "jdbc:mysql://localhost:3306/pingboard"));
        cfg.setUsername(env("DB_USER", "pingboard"));
        cfg.setPassword(env("DB_PASSWORD", ""));
        cfg.setMaximumPoolSize(10);
        cfg.setConnectionTimeout(5000);
        DS = new HikariDataSource(cfg);
    }

    private Db() {
    }

    public static Connection get() throws SQLException {
        return DS.getConnection();
    }

    public static void close() {
        DS.close();
    }

    private static String env(String key, String fallback) {
        String v = System.getenv(key);
        return v == null ? fallback : v;
    }
}