package agregador.repositorio;

import agregador.dominio.Informacion.Coleccion;
import java.util.ArrayList;
import java.util.List;

public class RepositrioColecciones {
  public static List<Coleccion> colecciones= new ArrayList<Coleccion>();

  public void agregar(Coleccion coleccion) {
    colecciones.add(coleccion);
  }
}
