package com.example.securerecordsapp.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {

    private static final HikariDataSource dataSource;

    static {

        Dotenv dotenv = Dotenv.load();

        HikariConfig config = new HikariConfig();

        String url = "jdbc:mysql://"
                + dotenv.get("DB_HOST") + ":"
                + dotenv.get("DB_PORT") + "/"
                + dotenv.get("DB_NAME");

        config.setJdbcUrl(url);
        config.setUsername(dotenv.get("DB_USER"));
        config.setPassword(dotenv.get("DB_PASSWORD"));

        dataSource = new HikariDataSource(config);
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
