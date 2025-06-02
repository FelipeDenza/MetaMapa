package repositorio;

import dominio.Informacion.Coleccion;
import dominio.Solicitud.SolicitudEliminacion;
import java.util.ArrayList;
import java.util.List;

public class RepositrioColecciones {
  public static List<Coleccion> colecciones= new ArrayList<Coleccion>();

  public void agregar(Coleccion coleccion) {
    colecciones.add(coleccion);
  }
}
