package model;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    public static final String HOSTNAME = "localhost";
    public static final String PORT = "1444";

    public static final String DBNAME = "Assignment";

    public static final String USERNAME = "sa";
    public static final String PASSWORD = "123456789";

    public static Connection getConnection() {

        String connectionURL =
                "jdbc:sqlserver://"
                + HOSTNAME + ":" + PORT + ";"
                + "databaseName=" + DBNAME + ";"
                + "encrypt=true;"
                + "trustServerCertificate=true;";

        try {

            Class.forName(
                    "com.microsoft.sqlserver.jdbc.SQLServerDriver"
            );

            return DriverManager.getConnection(
                    connectionURL,
                    USERNAME,
                    PASSWORD
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}