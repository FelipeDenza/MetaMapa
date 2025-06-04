package ar.edu.utn.frba.dds.repositorio;

import ar.edu.utn.frba.dds.dominio.Informacion.Coleccion;
import java.util.ArrayList;
import java.util.List;

public class RepositrioColecciones {
  public static List<Coleccion> colecciones= new ArrayList<Coleccion>();

  public void agregar(Coleccion coleccion) {
    colecciones.add(coleccion);
  }
}
