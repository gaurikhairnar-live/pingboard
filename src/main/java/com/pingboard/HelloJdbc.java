package com.pingboard;

import java.sql.Connection;
import java.sql.DriverManager;

public class HelloJdbc {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/pingboard";
        try (Connection c = DriverManager.getConnection(url, "pingboard", "change_me_123")) {
            System.out.println("connected: " + !c.isClosed());
        }
    }
}
