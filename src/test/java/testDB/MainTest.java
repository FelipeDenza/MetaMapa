package testDB;

import java.sql.Connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainTest {

    private static Connection conn;

    public static Connection getConnection() throws SQLException {
      if (conn == null || conn.isClosed()) {
//        conn = DriverManager.getConnection(
//            "jdbc:hsqldb:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_DELAY=-1", "sa", "");
        // Ahora (en Archivo)
        conn = DriverManager.getConnection(
            "jdbc:hsqldb:file:./testdb;DB_CLOSE_DELAY=-1", "sa", "");
      }
      return conn;
    }

    public static void setupDatabase() throws SQLException {
      Connection conn = getConnection();
      try (Statement stmt = conn.createStatement()) {
        stmt.execute("CREATE TABLE IF NOT EXISTS usuarios (id INT IDENTITY PRIMARY KEY, nombre VARCHAR(100))");
      }
    }

    public static void clearDatabase() throws SQLException {
      Connection conn = getConnection();
      try (Statement stmt = conn.createStatement()) {
        stmt.execute("DROP TABLE usuarios IF EXISTS");
      }
    }

}
