package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {

    // 1. DRIVER  org.postgresql.Driver
    public static final String DRIVER = "org.postgresql.Driver";

    // 2. URL jdbc:postgresql://localhost:5432/postgres
    public static final String URL = "jdbc:postgresql://localhost:5432/demo_ss17";

    // 3. USERNAME postgres
    public static final String USERNAME = "postgres";

    // 4. PASSWORD 123456
    public static final String PASSWORD = "123456";

    public static Connection openConnection() {

        // khai báo thông số driver cho ứng dụng java biết
        try {
            Class.forName(DRIVER);

            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return conn;
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
