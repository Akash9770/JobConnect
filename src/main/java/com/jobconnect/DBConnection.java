package com.jobconnect;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521:xe";

    private static final String USERNAME =
            "SYSTEM";

    private static final String PASSWORD =
            "xxxxx";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            con = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

            System.out.println("Oracle Database Connected Successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        }

        return con;
    }

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {

            System.out.println("Connection Test Successful!");

        } else {

            System.out.println("Connection Failed!");

        }
    }
}