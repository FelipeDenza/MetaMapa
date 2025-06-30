package repositorios;

import dominio.Informacion.Coleccion;
import java.util.ArrayList;
import java.util.List;

public class RepositorioColecciones {
  public static List<Coleccion> colecciones= new ArrayList<Coleccion>();

  public void agregar(Coleccion coleccion) {
    colecciones.add(coleccion);
  }
}
