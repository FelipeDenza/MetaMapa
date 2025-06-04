package ar.edu.utn.frba.dds.dominio.Informacion;

import java.util.ArrayList;
import java.util.List;


public class FuenteEstaticaIncendios extends FuenteEstatica {

  public FuenteEstaticaIncendios(String rutaArchivo) {
    super(rutaArchivo);
  }

  @Override
  public List<Hecho> leerHechos() {
    List<Hecho> hechos = new ArrayList<>();
    /*
     * ToDo
     */
    return hechos;
  }

}
