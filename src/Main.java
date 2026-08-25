import java.sql.Connection;
import java.sql.SQLException;

import database.DBConnection;

public class Main {

    public static void main(String[] args) throws SQLException {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("Uspesna konekcija!");
        }
    }
}
