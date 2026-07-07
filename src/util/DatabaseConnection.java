package util;

import exceptions.DatabaaceConnectionExceprions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


    public class DatabaseConnection {
        private static final String url = "jdbc:postgresql://localhost:5432/librarymanagementsystem";
        private static final String username = "postgres";
        private static final String password = "20001379";

        public Connection getConnection() {
            try {
                return DriverManager.getConnection("jdbc:postgresql://localhost:5432/librarymanagementsystem", "postgres", "20001379");
            } catch (SQLException var2) {
                throw new DatabaaceConnectionExceprions("Connection Failed !!!");
            }
        }
    }