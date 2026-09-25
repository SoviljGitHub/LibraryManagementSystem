package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String HOST =
            System.getProperty("os.name").toLowerCase().contains("linux")
            ? "172.25.176.1"
            : "localhost";

    private static final String URL =
            "jdbc:sqlserver://" + HOST +
            ":1433;databaseName=LibraryManagmentSystem;encrypt=false";

    public static Connection getConnection() throws SQLException {

        if (System.getProperty("os.name").toLowerCase().contains("linux")) {

            String username = System.getenv("DB_USERNAME");
            String password = System.getenv("DB_PASSWORD");

            return DriverManager.getConnection(URL, username, password);

        } else {

            return DriverManager.getConnection(
                    URL + ";integratedSecurity=true"
            );
        }
    }
}
