package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String URL
            = "jdbc:postgresql://localhost:5432/laundry";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Penssni191123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
