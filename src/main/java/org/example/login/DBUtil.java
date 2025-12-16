package org.example.login;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/logindb?useSSL=false&serverTimezone=UTC",
                "root",
                "083912abc"
        );
    }
}
