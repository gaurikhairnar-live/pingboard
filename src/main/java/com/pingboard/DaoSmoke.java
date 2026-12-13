package com.pingboard;

import com.pingboard.dao.*;
import com.pingboard.model.Monitor;
import com.pingboard.util.Db;
import java.util.List;

public class DaoSmoke {
    public static void main(String[] args) {
        UserDao users = new UserDao();
        MonitorDao monitors = new MonitorDao();

        String email = "test" + System.currentTimeMillis() + "@example.com";
        long userId = users.create(email, "fake_hash_for_now", "Test User");
        System.out.println("created user " + userId);

        try {
            users.create(email, "x", "Duplicate");
            System.out.println("BUG: duplicate email was accepted");
        } catch (DataAccessException e) {
            System.out.println("OK: duplicate email rejected");
        }

        long m1 = monitors.create(userId, "My site", "https://example.com", 300, 10000, 200);
        long m2 = monitors.create(userId, "My API", "https://example.org", 60, 5000, 200);
        List<Monitor> list = monitors.findByUser(userId);
        System.out.println("monitors for user: " + list.size());

        System.out.println("pause m1: " + monitors.setActive(m1, userId, false));
        System.out.println("other user deleting m2 (should be false): " + monitors.delete(m2, userId + 9999));
        System.out.println("owner deleting m2 (should be true): " + monitors.delete(m2, userId));

        System.out.println("find unknown email: " + users.findByEmail("nobody@x.com").isPresent());
        Db.close();
    }
}