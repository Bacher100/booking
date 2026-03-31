package com.booking.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Queue;

public class ConnectionPool {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/conference_booking";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";
    private static final int POOL_SIZE = 10;

    private static ConnectionPool instance;
    private Queue<Connection> pool;

    private ConnectionPool() {
        pool = new LinkedList<>();
        initializePool();
    }

    public static synchronized ConnectionPool getInstance() {
        if (instance == null) {
            instance = new ConnectionPool();
        }
        return instance;
    }

    private void initializePool() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            for (int i = 0; i < POOL_SIZE; i++) {
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                pool.add(conn);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public synchronized Connection getConnection() {
        if (pool.isEmpty()) {
            try {
                return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            } catch (SQLException e) {
                e.printStackTrace();
                return null;
            }
        }
        return pool.poll();
    }

    public synchronized void releaseConnection(Connection conn) {
        if (conn != null && pool.size() < POOL_SIZE) {
            pool.add(conn);
        }
    }

    public void closeAll() {
        for (Connection conn : pool) {
            try {
                if (!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}