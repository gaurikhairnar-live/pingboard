
package com.pingboard;

import com.pingboard.util.Db;
import java.sql.Connection;

public class HelloJdbc {

    public static void main(String[] args) throws Exception {

        try (Connection c = Db.get()) {

            System.out.println("connected: " + !c.isClosed());

        }

        Db.close();
    }
}
