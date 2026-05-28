package com.example.securerecordsapp;

import com.example.securerecordsapp.util.DBConnection;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection conn = DBConnection.getConnection()) {

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

        } catch (Exception e) {

            System.out.println("CONNECTION FAILED!");
            e.printStackTrace();
        }
    }
}