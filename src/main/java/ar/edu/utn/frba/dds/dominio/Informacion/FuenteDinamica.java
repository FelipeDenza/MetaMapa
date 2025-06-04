package ar.edu.utn.frba.dds.dominio.Informacion;

import java.util.ArrayList;
import java.util.List;

public class FuenteDinamica implements Fuente {
  List<Hecho> hechosSubidos = new ArrayList<Hecho>();

  public void agregar(Hecho hechoNuevo) {
    hechosSubidos.add(hechoNuevo);
  }


  public List<Hecho> leerHechos() {
    return hechosSubidos;
  }
}
