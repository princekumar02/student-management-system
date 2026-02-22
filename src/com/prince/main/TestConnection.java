package com.prince.main;

import java.sql.Connection;
import com.prince.util.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection connection = DBConnection.getConnection();
            System.out.println("Database Connected Successfully!");
            connection.close();
        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }
}