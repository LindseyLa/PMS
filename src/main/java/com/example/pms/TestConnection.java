package com.example.pms;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        DBConnection db = new DBConnection ();

        Connection con = db.getConnection();

        if (con != null) {
            System.out.println("✅ Database connected successfully!");
        } else {
            System.out.println("❌ Connection failed.");
        }
    }
}
