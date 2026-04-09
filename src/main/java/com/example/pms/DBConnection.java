package com.example.pms;

import java.sql.*;
import java.util.logging.Logger;


//connection to the MySQL Database
public class DBConnection {

    protected Connection con = null;
    protected Statement stat = null;
    protected PreparedStatement ps = null;
    protected ResultSet rst = null;

    private static final Logger logger = Logger.getLogger(DBConnection.class.getName());


    public DBConnection() {
        createConnection();
    }

    public void createConnection() {
        try {


            String JDBC_URL = "jdbc:mysql://localhost:3306/pms";
            con = DriverManager.getConnection(JDBC_URL, "root", "mysql");

            stat = con.createStatement();
            //ps = con.prepareStatement("");
        }
        catch(SQLException e) {
            // Log the exception using the Java logger
            logger.severe("An error occurred: Database connectivity failed");
            logger.severe(e.toString());
            System.exit(0);
        }
    }
    public Connection getConnection(){
        return con;
    }
}