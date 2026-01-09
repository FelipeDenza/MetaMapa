package testDB;

import dominio.Solicitud.SolicitudEliminacion;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import repositorios.RepositorioSolicitudes;


public class DBtest {

  @BeforeEach
  void setup() throws Exception {
    MainTest.clearDatabase();
    MainTest.setupDatabase();
  }

  @AfterEach
  void teardown() throws Exception {

    Connection conn = MainTest.getConnection();
    if (conn != null && !conn.isClosed()) {
      conn.close();
    }
  }

  @Test
  void testInsertUsuario() throws Exception {
    Connection conn = MainTest.getConnection();
    try (PreparedStatement ps = conn.prepareStatement("INSERT INTO usuarios(nombre) VALUES(?)")) {
      ps.setString(1, "Felipeee");
      ps.executeUpdate();
    }

    try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM usuarios");
         ResultSet rs = ps.executeQuery()) {
      rs.next();
      Assertions.assertEquals(1, rs.getInt(1));
    }
  }


  }

