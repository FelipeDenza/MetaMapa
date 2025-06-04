package ar.edu.utn.frba;

import fuenteProxy.dominio.Conexion;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.*;

public class FuenteProxyTest {

  private Conexion conexion;

  @BeforeEach
  void initConexion() {
    conexion = mock(Conexion.class);
  }

}
