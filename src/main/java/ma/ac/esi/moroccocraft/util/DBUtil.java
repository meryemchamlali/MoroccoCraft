package ma.ac.esi.moroccocraft.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL      = "jdbc:postgresql://aws-0-eu-west-1.pooler.supabase.com:6543/postgres";
    private static final String USER     = "postgres.gxlaomvqcswqosnmrzxy";
    private static final String PASSWORD = "Meryemch@2004";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver PostgreSQL introuvable.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}